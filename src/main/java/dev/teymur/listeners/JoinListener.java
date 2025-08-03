package dev.teymur.listeners;

import dev.teymur.HubPlugin;
import dev.teymur.utils.*;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

public class JoinListener implements Listener {

    private final HubPlugin plugin;

    public JoinListener(HubPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        Player player = event.getPlayer();
        player.setAllowFlight(true);

        // Join message
        String joinMsg = plugin.getConfig().getString("join-message", "&a%player% joined the hub!");
        joinMsg = MessageUtil.parse(player, joinMsg);
        event.setJoinMessage(joinMsg);

        // Clear inventory and give hub items
        PlayerUtils.clearInventory(player);
        HubItemsUtil.giveHubItems(player);
        FireworkUtil.launchFirework(player);

        // Teleport to spawn
        Location spawn = SpawnUtils.loadSpawn(plugin);
        if (spawn != null) {
            player.teleport(spawn);
            String teleportMsg = plugin.getConfig().getString("spawn-teleported", "&aTeleported to spawn.");
            player.sendMessage(MessageUtil.color(teleportMsg));
        }

        // Send welcome title and subtitle
        String title = plugin.getConfig().getString("welcome-title", "&a[ HUB ]");
        String subtitle = plugin.getConfig().getString("welcome-subtitle", "&7Welcome, &b%player%&7!");
        TitleUtil.sendTitle(player, title, subtitle.replace("%player%", player.getName()));
    }
}
