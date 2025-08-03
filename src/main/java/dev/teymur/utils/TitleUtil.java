package dev.teymur.utils;

import org.bukkit.entity.Player;

public class TitleUtil {

    public static void sendTitle(Player player, String title, String subtitle) {
        player.sendTitle(
                MessageUtil.parse(player,title),
                MessageUtil.parse(player,subtitle)
        );
    }
}
