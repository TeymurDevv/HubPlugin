package dev.teymur.utils;

import org.bukkit.GameMode;
import org.bukkit.entity.Player;

public class PlayerUtils {

    public static void clearInventory(Player player) {
        player.getInventory().clear();
        player.getInventory().setArmorContents(null);
    }

    public static void setAdventureMode(Player player) {
        player.setGameMode(GameMode.ADVENTURE);
    }
}
