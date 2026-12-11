package net.kingproductions.splitbornAPI.Cutscene;

import com.github.retrooper.packetevents.PacketEvents;
import com.github.retrooper.packetevents.protocol.entity.data.EntityData;
import com.github.retrooper.packetevents.protocol.entity.data.EntityDataTypes;
import com.github.retrooper.packetevents.protocol.entity.type.EntityTypes;
import com.github.retrooper.packetevents.util.Vector3d;
import com.github.retrooper.packetevents.wrapper.PacketWrapper;
import com.github.retrooper.packetevents.wrapper.play.server.*;
import io.github.retrooper.packetevents.util.SpigotConversionUtil;
import net.kingproductions.splitbornAPI.HideManagerContainer.HideManager;
import org.bukkit.Bukkit;
import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.player.PlayerChangedWorldEvent;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.event.server.PluginDisableEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitTask;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Level;

public final class Cutscene {

    private static final int TELEPORT_DURATION_INDEX = 10;
    private static final int MAX_INTERPOLATION = 59;
    private static final double MAX_PACKET_DISTANCE = 32.0;
    private static final Map<UUID, Session> ACTIVE = new ConcurrentHashMap<>();
    private static Plugin plugin;
    private static Events events;

    private final Player player;
    private final List<Step> steps = new ArrayList<>();
    private Location start;
    private Runnable onFinish = () -> {};
    private Runnable onCancel = () -> {};
    private boolean smooth = true;
    private boolean lockMovement = true;
    private int keyframeInterval = 5;

    private Cutscene(Player player) {
        this.player = Objects.requireNonNull(player, "player");
    }

    public static void init(Plugin owner) {
        requireMainThread();
        Objects.requireNonNull(owner, "plugin");
        if (plugin == owner) return;
        if (plugin != null) throw new IllegalStateException("Cutscene already initialized");
        plugin = owner;
        events = new Events();
        Bukkit.getPluginManager().registerEvents(events, owner);
    }

    public static void setPumpkinOverlay(Player player, boolean enabled) {
        ItemStack helmet = enabled ? new ItemStack(Material.CARVED_PUMPKIN) : player.getInventory().getHelmet();

        if (helmet == null) {
            helmet = new ItemStack(Material.AIR);
        }
        PacketEvents.getAPI().getPlayerManager().sendPacket(player, new WrapperPlayServerSetPlayerInventory(39, SpigotConversionUtil.fromBukkitItemStack(helmet)));
    }

    private static void setHandHidden(Player player, boolean hidden) {
        float gameMode = hidden ? 3f : switch (player.getGameMode()) {
            case SURVIVAL -> 0f;
            case CREATIVE -> 1f;
            case ADVENTURE -> 2f;
            case SPECTATOR -> 3f;
        };

        PacketEvents.getAPI().getPlayerManager().sendPacket(player, new WrapperPlayServerChangeGameState(WrapperPlayServerChangeGameState.Reason.CHANGE_GAME_MODE, gameMode));
    }

    public static void shutdown() {
        requireMainThread();
        for (Session session : List.copyOf(ACTIVE.values())) {
            session.finish(false, session.player.isOnline(), false);
        }
        if (events != null) HandlerList.unregisterAll(events);
        events = null;
        plugin = null;
    }

    public static Cutscene create(Player player) {
        requireMainThread();
        return new Cutscene(player);
    }

    public Cutscene start(Location location) {
        start = copyLocation(location);
        return this;
    }

    public Cutscene moveTo(Location location, int ticks) {
        if (ticks <= 0) throw new IllegalArgumentException("Movement duration must be positive");
        steps.add(new Step(copyLocation(location), ticks));
        return this;
    }

    public Cutscene stay(int ticks) {
        if (ticks < 0) throw new IllegalArgumentException("Stay duration cannot be negative");
        if (ticks > 0) steps.add(new Step(null, ticks));
        return this;
    }

    public Cutscene onFinish(Runnable callback) {
        onFinish = Objects.requireNonNull(callback);
        return this;
    }

    public Cutscene onCancel(Runnable callback) {
        onCancel = Objects.requireNonNull(callback);
        return this;
    }

    public Cutscene linear() {
        smooth = false;
        keyframeInterval = MAX_INTERPOLATION;
        return this;
    }

    public Cutscene smooth() {
        smooth = true;
        keyframeInterval = 5;
        return this;
    }

    public Cutscene keyframeInterval(int ticks) {
        if (ticks < 1 || ticks > MAX_INTERPOLATION) {
            throw new IllegalArgumentException("Keyframe interval must be between 1 and 59 ticks");
        }
        keyframeInterval = ticks;
        return this;
    }

    public Cutscene lockMovement(boolean lock) {
        lockMovement = lock;
        return this;
    }

    public void play() {
        requireMainThread();
        if (plugin == null || !plugin.isEnabled()) {
            throw new IllegalStateException("Call Cutscene.init(plugin) in onEnable first");
        }
        if (start == null) throw new IllegalStateException("Missing start location");
        if (steps.isEmpty()) throw new IllegalStateException("No cutscene steps");
        if (!player.isOnline() || player.isDead()) return;
        if (player.isInsideVehicle() || player.getGameMode() == GameMode.SPECTATOR) {
            throw new IllegalStateException("Player must not be riding or spectating");
        }
        if (!player.getWorld().equals(start.getWorld())) {
            throw new IllegalArgumentException("Camera must be in the player's world");
        }

        Location previous = start;
        requireSentChunk(player, previous);
        for (Step step : steps) {
            if (step.target() == null) continue;
            if (!start.getWorld().equals(step.target().getWorld())) {
                throw new IllegalArgumentException("All keyframes must be in the same world");
            }
            double maxSpeed = previous.distance(step.target()) / step.ticks() * (smooth ? 1.5 : 1.0);
            if (maxSpeed > MAX_PACKET_DISTANCE) {
                throw new IllegalArgumentException("Movement is too fast for smooth interpolation");
            }
            requireSentChunk(player, step.target());
            previous = step.target();
        }

        Session existing = ACTIVE.get(player.getUniqueId());
        if (existing != null) existing.finish(false, true, false);

        Session session = new Session(this);
        ACTIVE.put(player.getUniqueId(), session);
        try {
            session.begin();
            setHandHidden(player, true);
            HideManager.HideEntityForUnworthy(player, player);
            setPumpkinOverlay(player, true);

            Bukkit.getScheduler().runTaskLater(plugin, () ->{
                setPumpkinOverlay(player, false);
            }, 20);
        } catch (RuntimeException exception) {
            session.finish(false, player.isOnline(), false);
            throw exception;
        }
    }

    public static boolean isPlaying(Player player) {
        return isPlaying(player.getUniqueId());
    }

    public static boolean isPlaying(UUID uuid) {
        return uuid != null && ACTIVE.containsKey(uuid);
    }

    public static void stop(Player player) {
        requireMainThread();
        Session session = ACTIVE.get(player.getUniqueId());
        if (session != null){
            session.finish(false, player.isOnline(), true);
        }
    }

    private record Step(Location target, int ticks) {}

    private static final class Session {

        private final Player player;
        private final Plugin owner;
        private final Location start;
        private final List<Step> steps;
        private final Runnable onFinish;
        private final Runnable onCancel;
        private final boolean smooth;
        private final boolean lockMovement;
        private final int keyframeInterval;
        private final int cameraId;

        private BukkitTask task;
        private Location current;
        private int stepIndex;
        private int elapsed;
        private int wait;
        private int interpolationDuration = -1;
        private boolean spawned;
        private boolean attached;
        private boolean ending;
        private boolean closed;

        private Session(Cutscene builder) {
            player = builder.player;
            owner = plugin;
            start = builder.start.clone();
            current = start.clone();
            steps = List.copyOf(builder.steps);
            onFinish = builder.onFinish;
            onCancel = builder.onCancel;
            smooth = builder.smooth;
            lockMovement = builder.lockMovement;
            keyframeInterval = builder.keyframeInterval;
            cameraId = Bukkit.getUnsafe().nextEntityId(player.getWorld());
        }

        private void begin() {
            spawned = true;
            send(player, new WrapperPlayServerSpawnEntity(
                    cameraId, Optional.of(UUID.randomUUID()), EntityTypes.ITEM_DISPLAY,
                    vector(start), start.getPitch(), start.getYaw(), start.getYaw(),
                    0, Optional.of(Vector3d.zero())
            ));
            send(player, new WrapperPlayServerEntityMetadata(cameraId, List.of(
                    new EntityData<>(5, EntityDataTypes.BOOLEAN, true),
                    new EntityData<>(TELEPORT_DURATION_INDEX, EntityDataTypes.INT, 0)
            )));
            interpolationDuration = 0;
            send(player, new WrapperPlayServerEntityTeleport(
                    cameraId, vector(start), start.getYaw(), start.getPitch(), false
            ));
            task = Bukkit.getScheduler().runTaskTimer(owner, this::tick, 2L, 1L);
        }

        private void tick() {
            if (closed) return;
            try {
                if (!player.isOnline() || player.isDead()
                        || !player.getWorld().equals(start.getWorld())
                        || player.isInsideVehicle()
                        || player.getGameMode() == GameMode.SPECTATOR) {
                    finish(false, player.isOnline(), true);
                    return;
                }
                if (!attached) {
                    requireSentChunk(player, start);
                    send(player, new WrapperPlayServerCamera(cameraId));
                    attached = true;
                    wait = 1;
                    return;
                }
                if (wait > 0 && --wait > 0) return;
                if (ending) {
                    finish(true, true, true);
                    return;
                }
                if (stepIndex >= steps.size()) {
                    ending = true;
                    wait = 2;
                    return;
                }

                Step step = steps.get(stepIndex);
                if (step.target() == null) {
                    wait = step.ticks();
                    stepIndex++;
                    return;
                }

                double maxSpeed = current.distance(step.target()) / step.ticks()
                        * (smooth ? 1.5 : 1.0);
                int distanceInterval = maxSpeed == 0 ? MAX_INTERPOLATION
                        : Math.max(1, (int) Math.floor(MAX_PACKET_DISTANCE / maxSpeed));
                int delta = Math.min(step.ticks() - elapsed,
                        Math.min(keyframeInterval, distanceInterval));
                elapsed += delta;
                double progress = (double) elapsed / step.ticks();
                double t = smooth ? progress * progress * (3.0 - 2.0 * progress) : progress;
                Location next = interpolate(current, step.target(), t);
                requireSentChunk(player, next);
                sendMovement(next, delta);
                wait = delta;

                if (elapsed == step.ticks()) {
                    current = step.target().clone();
                    elapsed = 0;
                    stepIndex++;
                }
            } catch (RuntimeException exception) {
                owner.getLogger().log(Level.WARNING, "Cutscene interrupted for " + player.getName(), exception);
                finish(false, player.isOnline(), true);
            }
        }

        private void sendMovement(Location destination, int duration) {
            if (interpolationDuration != duration) {
                send(player, new WrapperPlayServerEntityMetadata(cameraId, List.of(
                        new EntityData<>(TELEPORT_DURATION_INDEX, EntityDataTypes.INT, duration)
                )));
                interpolationDuration = duration;
            }
            send(player, new WrapperPlayServerEntityTeleport(
                    cameraId, vector(destination), destination.getYaw(), destination.getPitch(), false
            ));
        }

        private void finish(boolean completed, boolean sendCleanup, boolean callback) {
            setPumpkinOverlay(player, false);

            if (closed) return;
            closed = true;
            ACTIVE.remove(player.getUniqueId(), this);
            if (task != null) task.cancel();

            if (sendCleanup && player.isOnline()) {
                try {
                    if (attached) send(player, new WrapperPlayServerCamera(player.getEntityId()));
                } catch (RuntimeException exception) {
                    owner.getLogger().log(Level.WARNING, "Could not reset cutscene camera", exception);
                }
                try {
                    if (spawned) send(player, new WrapperPlayServerDestroyEntities(cameraId));
                } catch (RuntimeException exception) {
                    owner.getLogger().log(Level.WARNING, "Could not remove cutscene camera", exception);
                }

                setHandHidden(player, false);
                HideManager.UnhideEntityForEveryone(player);
                setPumpkinOverlay(player, false);
            }

            if (callback) {
                try {
                    (completed ? onFinish : onCancel).run();
                } catch (RuntimeException exception) {
                    owner.getLogger().log(Level.WARNING, "Cutscene callback failed", exception);
                }
            }
        }
    }

    private static final class Events implements Listener {

        @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
        public void onMove(PlayerMoveEvent event) {
            if (event instanceof PlayerTeleportEvent) return;
            Location to = event.getTo();
            Location from = event.getFrom();
            if (locked(event.getPlayer()) && (from.getX() != to.getX() || from.getY() != to.getY() || from.getZ() != to.getZ())) {
                event.setCancelled(true);
            }
        }

        @EventHandler(priority = EventPriority.LOWEST)
        public void onInteract(PlayerInteractEvent event) {
            if (locked(event.getPlayer())) event.setCancelled(true);
        }

        @EventHandler(priority = EventPriority.LOWEST)
        public void onInteractEntity(PlayerInteractEntityEvent event) {
            if (locked(event.getPlayer())) event.setCancelled(true);
        }

        @EventHandler(priority = EventPriority.LOWEST)
        public void onAttack(EntityDamageByEntityEvent event) {
            if (event.getDamager() instanceof Player player && locked(player)) event.setCancelled(true);
        }

        @EventHandler(priority = EventPriority.LOWEST)
        public void onBreak(BlockBreakEvent event) {
            if (locked(event.getPlayer())) event.setCancelled(true);
        }

        @EventHandler(priority = EventPriority.LOWEST)
        public void onPlace(BlockPlaceEvent event) {
            if (locked(event.getPlayer())) event.setCancelled(true);
        }

        @EventHandler(priority = EventPriority.LOWEST)
        public void onDrop(PlayerDropItemEvent event) {
            if (locked(event.getPlayer())) event.setCancelled(true);
        }

        @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
        public void onTeleport(PlayerTeleportEvent event) {
            stop(event.getPlayer());
        }

        @EventHandler
        public void onWorldChange(PlayerChangedWorldEvent event) {
            stop(event.getPlayer());
        }

        @EventHandler
        public void onDeath(PlayerDeathEvent event) {
            stop(event.getEntity());
        }

        @EventHandler
        public void onQuit(PlayerQuitEvent event) {
            Session session = ACTIVE.get(event.getPlayer().getUniqueId());
            if (session != null) session.finish(false, false, false);
        }

        @EventHandler
        public void onDisable(PluginDisableEvent event) {
            if (event.getPlugin() == plugin) shutdown();
        }
    }

    private static boolean locked(Player player) {
        Session session = ACTIVE.get(player.getUniqueId());
        return session != null && session.lockMovement;
    }

    private static void send(Player player, PacketWrapper<?> packet) {
        PacketEvents.getAPI().getPlayerManager().sendPacket(player, packet);
    }

    private static Location copyLocation(Location location) {
        Objects.requireNonNull(location, "location");
        if (location.getWorld() == null) throw new IllegalArgumentException("Location has no world");
        location.checkFinite();
        return location.clone();
    }

    private static void requireSentChunk(Player player, Location location) {
        int x = location.getBlockX() >> 4;
        int z = location.getBlockZ() >> 4;
        long key = ((long) x & 0xffffffffL) | (((long) z & 0xffffffffL) << 32);
        if (!player.isChunkSent(key)) {
            throw new IllegalStateException("Camera chunk has not been sent to player: " + x + ", " + z);
        }
    }

    private static Vector3d vector(Location location) {
        return new Vector3d(location.getX(), location.getY(), location.getZ());
    }

    private static Location interpolate(Location from, Location to, double t) {
        float yawDelta = ((to.getYaw() - from.getYaw()) % 360F + 540F) % 360F - 180F;
        return new Location(from.getWorld(),
                from.getX() + (to.getX() - from.getX()) * t,
                from.getY() + (to.getY() - from.getY()) * t,
                from.getZ() + (to.getZ() - from.getZ()) * t,
                from.getYaw() + (float) (yawDelta * t),
                from.getPitch() + (float) ((to.getPitch() - from.getPitch()) * t));
    }

    private static void requireMainThread() {
        if (!Bukkit.isPrimaryThread()) throw new IllegalStateException("Cutscene must be used on the server thread");
    }
}
