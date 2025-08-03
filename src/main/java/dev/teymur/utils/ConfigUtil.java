package dev.teymur.utils;

import org.bukkit.configuration.file.FileConfiguration;

public class ConfigUtil {

    public static String getColoredString(FileConfiguration config, String path, String def) {
        return MessageUtil.color(config.getString(path, def));
    }

    public static boolean getBoolean(FileConfiguration config, String path, boolean def) {
        return config.get(path) != null ? config.getBoolean(path) : def;
    }
}
