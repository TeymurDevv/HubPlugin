package dev.teymur.listeners;

import dev.teymur.HubPlugin;
import dev.teymur.utils.MessageUtil;
import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerToggleFlightEvent;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.util.Vector;

import java.util.HashMap;
import java.util.UUID;

public class DoubleJumpListener implements Listener {

    private final HubPlugin plugin;
    private final HashMap<UUID, Long> cooldowns = new HashMap<>();

    public DoubleJumpListener(HubPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onDoubleJump(PlayerToggleFlightEvent event) {
        if (!plugin.getConfig().getBoolean("double-jump.enabled", true)) return;

        Player player = event.getPlayer();

        if (!player.getAllowFlight() || player.isFlying()) return;

        // Cancel normal flight
        event.setCancelled(true);
        player.setAllowFlight(false);
        player.setFlying(false);

        // Cooldown
        UUID uuid = player.getUniqueId();
        long now = System.currentTimeMillis();
        long lastUsed = cooldowns.getOrDefault(uuid, 0L);
        long cooldownMs = plugin.getConfig().getLong("double-jump.cooldown-seconds", 3L) * 1000;

        if (now - lastUsed < cooldownMs) {
            long secondsLeft = (cooldownMs - (now - lastUsed)) / 1000;
            player.sendMessage(MessageUtil.color("&cWait " + secondsLeft + "s to double jump again."));
            return;
        }

        cooldowns.put(uuid, now);

        // Apply jump
        double strength = plugin.getConfig().getDouble("double-jump.strength", 1.2);
        Vector velocity = player.getLocation().getDirection().multiply(0.5).setY(strength);
        player.setVelocity(velocity);

        // Play sound
        String soundName = plugin.getConfig().getString("double-jump.sound", "BAT_TAKEOFF");
        try {
            Sound sound = Sound.valueOf(soundName);
            player.playSound(player.getLocation(), sound, 1f, 1f);
        } catch (IllegalArgumentException ignored) {}

        // Re-enable flight when player lands
        new BukkitRunnable() {
            @Override
            public void run() {
                if (!player.isOnline()) return;

                // Check if on ground
                if (player.isOnGround()) {
                    player.setAllowFlight(true);
                    cancel();
                }
            }
        }.runTaskTimer(plugin, 5L, 5L); // Check every 5 ticks
    }
}
