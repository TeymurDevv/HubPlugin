package dev.teymur.managers;

import dev.teymur.HubPlugin;
import dev.teymur.utils.MessageUtil;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.*;

import org.bukkit.scheduler.BukkitRunnable;

import java.util.HashMap;
import java.util.UUID;

public class AFKManager implements Listener {

    private final HubPlugin plugin;
    private final HashMap<UUID, Long> lastActive = new HashMap<>();

    public AFKManager(HubPlugin plugin) {
        this.plugin = plugin;
    }

    public void startAFKCheckTask() {
        if (!plugin.getConfig().getBoolean("afk-kick-enabled", true)) return;

        new BukkitRunnable() {
            @Override
            public void run() {
                long afkLimitMillis = plugin.getConfig().getLong("afk-kick-time-seconds", 300) * 1000;
                long now = System.currentTimeMillis();

                for (Player player : Bukkit.getOnlinePlayers()) {
                    UUID uuid = player.getUniqueId();
                    long lastTime = lastActive.getOrDefault(uuid, now);

                    if ((now - lastTime) >= afkLimitMillis) {
                        String kickMessage = MessageUtil.color(plugin.getConfig().getString("afk-kick-message", "&cYou have been kicked for being AFK too long."));
                        player.kickPlayer(kickMessage);
                        lastActive.remove(uuid);
                    }
                }
            }
        }.runTaskTimer(plugin, 20L, 20L * 10); // Check every 10 seconds
    }

    // Update last active time on player movement
    @EventHandler
    public void onPlayerMove(PlayerMoveEvent event) {
        if (hasMoved(event)) {
            lastActive.put(event.getPlayer().getUniqueId(), System.currentTimeMillis());
        }
    }

    // Update last active time on chat
    @EventHandler
    public void onPlayerChat(AsyncPlayerChatEvent event) {
        lastActive.put(event.getPlayer().getUniqueId(), System.currentTimeMillis());
    }

    // Update last active time on command usage
    @EventHandler
    public void onPlayerCommand(PlayerCommandPreprocessEvent event) {
        lastActive.put(event.getPlayer().getUniqueId(), System.currentTimeMillis());
    }

    // Helper method to check if player actually moved (not just head rotation)
    private boolean hasMoved(PlayerMoveEvent event) {
        return event.getFrom().getX() != event.getTo().getX() ||
                event.getFrom().getY() != event.getTo().getY() ||
                event.getFrom().getZ() != event.getTo().getZ();
    }
}
