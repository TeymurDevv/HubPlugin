package dev.teymur.utils;

import me.clip.placeholderapi.PlaceholderAPI;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class MessageUtil {

    public static void send(Player player, String message) {
        if (message == null || message.isEmpty() || player == null) return;
        player.sendMessage(parse(player, message));
    }

    public static String parse(Player player, String message) {
        if (message == null || player == null) return "";
        String colored = ChatColor.translateAlternateColorCodes('&', message);
        return PlaceholderAPI.setPlaceholders(player, colored);
    }

    public static List<String> parse(Player player, List<String> messages) {
        if (messages == null || player == null) return Collections.emptyList();
        return messages.stream()
                .map(line -> parse(player, line))
                .collect(Collectors.toList());
    }

    public static String color(String message) {
        return message == null ? "" : ChatColor.translateAlternateColorCodes('&', message);
    }

    public static List<String> color(List<String> messages) {
        if (messages == null) return Collections.emptyList();
        return messages.stream()
                .map(MessageUtil::color)
                .collect(Collectors.toList());
    }
}
