package net.kingproductions.splitbornAPI.Particles;

import org.bukkit.Color;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Particle;
import org.bukkit.World;
import org.bukkit.block.data.BlockData;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public final class PL {

    private PL() {
    }

    public static void spawn(Location location, Particle particle) {
        spawn(null, location, particle);
    }

    public static void spawn(Player viewer, Location location, Particle particle) {
        spawn(viewer, location, particle, 1, 0, 0, 0, 0, null);
    }

    public static void spawn(Location location, Particle particle, Object data) {
        spawn(null, location, particle, data);
    }

    public static void spawn(Player viewer, Location location, Particle particle, Object data) {
        spawn(viewer, location, particle, 1, 0, 0, 0, 0, data);
    }

    public static void spawn(Location location, Particle particle, int count) {
        spawn(null, location, particle, count);
    }

    public static void spawn(Player viewer, Location location, Particle particle, int count) {
        spawn(viewer, location, particle, count, 0, 0, 0, 0, null);
    }

    public static void spawn(Location location, Particle particle, int count, Object data) {
        spawn(null, location, particle, count, data);
    }

    public static void spawn(Player viewer, Location location, Particle particle,
                             int count, Object data) {
        spawn(viewer, location, particle, count, 0, 0, 0, 0, data);
    }

    public static void spawn(Location location, Particle particle, Color color, float size) {
        spawn(null, location, particle, color, size);
    }

    public static void spawn(Player viewer, Location location, Particle particle,
                             Color color, float size) {
        spawn(viewer, location, particle, 1, 0, 0, 0, 0,
                resolveColor(particle, color, size));
    }

    public static void spawn(Location location, Particle particle, Color from, Color to) {
        spawn(null, location, particle, from, to);
    }

    public static void spawn(Player viewer, Location location, Particle particle,
                             Color from, Color to) {
        if (particle.getDataType() != Particle.DustTransition.class) {
            throw new IllegalArgumentException(particle.name() + " does not support a dust color transition.");
        }
        spawn(viewer, location, particle, new Particle.DustTransition(from, to, 1.0F));
    }

    public static void spawn(Location location, Particle particle,
                             int count, double spread, double speed) {
        spawn(null, location, particle, count, spread, speed);
    }

    public static void spawn(Player viewer, Location location, Particle particle,
                             int count, double spread, double speed) {
        spawn(viewer, location, particle, count, spread, spread, spread, speed, null);
    }

    public static void spawn(Location location, Particle particle,
                             int count, double spread, double speed, Object data) {
        spawn(null, location, particle, count, spread, speed, data);
    }

    public static void spawn(Player viewer, Location location, Particle particle,
                             int count, double spread, double speed, Object data) {
        spawn(viewer, location, particle, count, spread, spread, spread, speed, data);
    }

    public static void spawn(Location location, Particle particle,
                             int count, double offsetX, double offsetY,
                             double offsetZ, double speed, Object data) {
        spawn(null, location, particle, count, offsetX, offsetY, offsetZ, speed, data);
    }

    public static void spawn(Player viewer, Location location, Particle particle,
                             int count, double offsetX, double offsetY,
                             double offsetZ, double speed, Object data) {
        World world = location.getWorld();

        if (world == null) return;

        if (viewer != null && (!viewer.isOnline() || !viewer.getWorld().equals(world))) {
            return;
        }

        Object resolvedData = resolveData(particle, data);

        if (viewer == null) {
            world.spawnParticle(particle, location, count,
                    offsetX, offsetY, offsetZ, speed, resolvedData, true);
        } else {
            viewer.spawnParticle(particle, location, count,
                    offsetX, offsetY, offsetZ, speed, resolvedData, true);
        }
    }

    private static Object resolveData(Particle particle, Object data) {
        Class<?> type = particle.getDataType();

        if (data == null) {
            return getDefaultData(particle);
        }

        if (type.isInstance(data)) {
            return data;
        }

        if (data instanceof Color color) {
            return resolveColor(particle, color, 1.0F);
        }

        if (data instanceof Material material) {
            if (type == BlockData.class && material.isBlock()) {
                return material.createBlockData();
            }

            if (type == ItemStack.class && material.isItem()) {
                return new ItemStack(material);
            }
        }

        if (data instanceof Number number) {
            if (type == Float.class) {
                return number.floatValue();
            }

            if (type == Integer.class) {
                return number.intValue();
            }
        }

        throw new IllegalArgumentException(particle.name() + " requires " + type.getSimpleName() + ", not " + data.getClass().getSimpleName());
    }

    private static Object resolveColor(Particle particle, Color color, float size) {
        Class<?> type = particle.getDataType();

        if (type == Particle.DustOptions.class) {
            return new Particle.DustOptions(color, size);
        }

        if (type == Particle.DustTransition.class) {
            return new Particle.DustTransition(color, color, size);
        }

        if (type == Particle.Spell.class) {
            return new Particle.Spell(color, 1.0F);
        }

        if (type == Color.class) {
            return color;
        }

        throw new IllegalArgumentException(particle.name() + " does not support RGB colors through this method.");
    }

    private static Object getDefaultData(Particle particle) {
        Class<?> type = particle.getDataType();

        if (type == Void.class) {
            return null;
        }

        if (type == Particle.DustOptions.class) {
            return new Particle.DustOptions(Color.RED, 1.0F);
        }

        if (type == Particle.DustTransition.class) {
            return new Particle.DustTransition(Color.RED, Color.ORANGE, 1.0F);
        }

        if (type == Particle.Spell.class) {
            return new Particle.Spell(Color.WHITE, 1.0F);
        }

        if (type == Color.class) {
            return Color.WHITE;
        }

        if (type == BlockData.class) {
            return Material.STONE.createBlockData();
        }

        if (type == ItemStack.class) {
            return new ItemStack(Material.STONE);
        }

        if (type == Float.class) {
            return particle == Particle.DRAGON_BREATH ? 1.0F : 0.0F;
        }

        if (type == Integer.class) {
            return 0;
        }

        throw new IllegalArgumentException(particle.name() + " requires custom data: " + type.getSimpleName());
    }
}
