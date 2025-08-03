package dev.teymur.listeners;

import dev.teymur.HubPlugin;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.util.Vector;

public class LaunchPadListener implements Listener {

    private final HubPlugin plugin;

    public LaunchPadListener(HubPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onMove(PlayerMoveEvent event) {
        Player p = event.getPlayer();
        Block b = p.getLocation().subtract(0, 1, 0).getBlock();

        if (!plugin.getConfig().getBoolean("launchpad.enabled", true)) return;

        Material launchPadMaterial = Material.getMaterial(plugin.getConfig().getString("launchpad.block", "GOLD_BLOCK"));
        double strength = plugin.getConfig().getDouble("launchpad.strength", 1.5);

        if (b.getType() == launchPadMaterial) {
            p.setVelocity(new Vector(0, strength, 0));

            String soundName = plugin.getConfig().getString("launchpad-sound", "BLAZE_HIT");
            Sound sound = Sound.valueOf(soundName.toUpperCase());
            p.playSound(p.getLocation(), sound, 1f, 1f);
        }
    }
}
