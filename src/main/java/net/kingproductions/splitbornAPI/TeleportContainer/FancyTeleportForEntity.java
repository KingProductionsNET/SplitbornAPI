package net.kingproductions.splitbornAPI.TeleportContainer;

import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.entity.ItemDisplay;
import org.bukkit.metadata.FixedMetadataValue;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.util.Vector;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.function.Consumer;

import static net.kingproductions.splitbornAPI.Main.SplitbornAPI.plugin;

public class FancyTeleportForEntity {

    public static Set<UUID> immediatelyStop = new HashSet<>();
    public static Set<UUID> entityNotPathingAnymore = new HashSet<>();

    private static final Map<UUID, MovementTask> activeMovements =
            new HashMap<>();

    public static void cancelMovement(Entity entity) {
        if (entity == null) return;

        MovementTask task = activeMovements.get(entity.getUniqueId());

        if (task != null) {
            task.finish(false);
        }
    }

    public static boolean isMoving(Entity entity) {
        return entity != null && activeMovements.containsKey(entity.getUniqueId());
    }

    public static void Start(
            Entity entity,
            Location loc2,
            int speed,
            Consumer<Entity> consumer
    ) {
        if (entity == null) return;

        startMovement(
                entity,
                entity.getLocation(),
                loc2,
                speed,
                consumer,
                false,
                plugin
        );
    }

    public static void startArc(Entity entity, Location loc1, Location loc2, int speed, Consumer<Entity> consumer, Plugin owner) {
        startMovement(
                entity,
                loc1,
                loc2,
                speed,
                consumer,
                true,
                owner
        );
    }

    private static void startMovement(
            Entity entity,
            Location loc1,
            Location loc2,
            int speed,
            Consumer<Entity> consumer,
            boolean arc,
            Plugin owner
    ) {
        if (entity == null || loc1 == null || loc2 == null) return;
        if (entity.isDead() || !entity.isValid()) return;

        if (loc1.getWorld() == null || loc2.getWorld() == null) return;
        if (!loc1.getWorld().equals(loc2.getWorld())) return;
        if (!entity.getWorld().equals(loc1.getWorld())) return;

        double distance = loc1.distance(loc2);

        if (!Double.isFinite(distance)) return;

        UUID uuid = entity.getUniqueId();
        cancelMovement(entity);

        immediatelyStop.remove(uuid);

        if (distance < (arc ? 0.2 : 0.5)) {
            boolean success = entity.teleport(loc2);

            if (success && consumer != null) {
                consumer.accept(entity);
            }

            return;
        }

        MovementTask task = new MovementTask(
                entity,
                loc1.clone(),
                loc2.clone(),
                Math.max(1, speed),
                consumer,
                arc,
                owner
        );

        task.runTaskTimer(owner, 0L, 1L);

        activeMovements.put(uuid, task);

        if (arc) {
            entity.setMetadata(
                    "ARC_MOVE",
                    new FixedMetadataValue(owner, "ARC_MOVE")
            );
        } else {
            entityNotPathingAnymore.add(uuid);
        }
    }

    private static class MovementTask extends BukkitRunnable {

        private final Entity entity;
        private final UUID uuid;

        private final Location loc1;
        private final Location loc2;

        private final int speed;
        private final int points;

        private final Consumer<Entity> consumer;
        private final boolean arc;
        private final Plugin owner;

        private int currentPoint = 0;

        private MovementTask(
                Entity entity,
                Location loc1,
                Location loc2,
                int speed,
                Consumer<Entity> consumer,
                boolean arc,
                Plugin owner
        ) {
            this.entity = entity;
            this.uuid = entity.getUniqueId();

            this.loc1 = loc1;
            this.loc2 = loc2;

            this.speed = speed;
            this.consumer = consumer;
            this.arc = arc;
            this.owner = owner;

            this.points = Math.max(
                    1,
                    (int) (loc1.distance(loc2) * 10.0)
            );
        }

        private void finish(boolean executeCallback) {
            if (!activeMovements.remove(uuid, this)) return;

            immediatelyStop.remove(uuid);

            if (arc) {
                entity.removeMetadata("ARC_MOVE", owner);
            } else {
                entityNotPathingAnymore.remove(uuid);
            }

            cancel();
            if (executeCallback && consumer != null) {
                consumer.accept(entity);
            }
        }

        @Override
        public void run() {
            try {
                if (entity.isDead() || !entity.isValid()) {
                    finish(true);
                    return;
                }

                if (immediatelyStop.contains(uuid)) {
                    finish(!arc);
                    return;
                }

                if (!entity.getWorld().equals(loc2.getWorld())) {
                    finish(false);
                    return;
                }

                for (int j = 0;
                     j < speed && currentPoint <= points;
                     j++) {

                    double ratio = currentPoint / (double) points;

                    double x = loc1.getX()
                            + ratio * (loc2.getX() - loc1.getX());

                    double y = loc1.getY()
                            + ratio * (loc2.getY() - loc1.getY());

                    double z = loc1.getZ()
                            + ratio * (loc2.getZ() - loc1.getZ());

                    if (arc) {
                        y += 4 * 9.0 * ratio * (1.0 - ratio);
                    }

                    Location nextLocation = new Location(
                            loc1.getWorld(),
                            x,
                            y,
                            z,
                            entity.getYaw(),
                            entity.getPitch()
                    );

                    if (arc || !(entity instanceof ItemDisplay)) {
                        Vector direction;

                        if (arc) {
                            direction = nextLocation.toVector()
                                    .subtract(
                                            entity.getLocation().toVector()
                                    );
                        } else {
                            direction = loc2.toVector()
                                    .subtract(nextLocation.toVector());
                        }

                        if (direction.lengthSquared() > 0.000001) {
                            nextLocation.setDirection(direction);
                        }
                    }

                    if (currentPoint >= points && arc) {
                        nextLocation = loc2.clone();
                    }

                    boolean success = entity.teleport(nextLocation);

                    if (activeMovements.get(uuid) != this) return;

                    currentPoint++;

                    if (currentPoint > points) {
                        if (!success) {
                            owner.getLogger().warning(
                                    "[Movement] Final teleport failed: " + uuid
                            );
                        }

                        finish(success);
                        return;
                    }
                }
            } catch (RuntimeException exception) {
                finish(false);
                throw exception;
            }
        }
    }
}