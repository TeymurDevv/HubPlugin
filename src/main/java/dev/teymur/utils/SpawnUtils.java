package dev.teymur.utils;

import dev.teymur.HubPlugin;
import org.bukkit.Bukkit;
import org.bukkit.Location;

public class SpawnUtils {

    public static Location loadSpawn(HubPlugin plugin) {
        if (!plugin.getConfig().isSet("spawn")) return null;
        try {
            return new Location(
                    Bukkit.getWorld(plugin.getConfig().getString("spawn.world")),
                    plugin.getConfig().getDouble("spawn.x"),
                    plugin.getConfig().getDouble("spawn.y"),
                    plugin.getConfig().getDouble("spawn.z"),
                    (float) plugin.getConfig().getDouble("spawn.yaw"),
                    (float) plugin.getConfig().getDouble("spawn.pitch")
            );
        } catch (Exception e) {
            return null;
        }
    }

    public static void saveSpawn(HubPlugin plugin, Location loc) {
        plugin.getConfig().set("spawn.world", loc.getWorld().getName());
        plugin.getConfig().set("spawn.x", loc.getX());
        plugin.getConfig().set("spawn.y", loc.getY());
        plugin.getConfig().set("spawn.z", loc.getZ());
        plugin.getConfig().set("spawn.yaw", loc.getYaw());
        plugin.getConfig().set("spawn.pitch", loc.getPitch());
        plugin.saveConfig();
    }
}
