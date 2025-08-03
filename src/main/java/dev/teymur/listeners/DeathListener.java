package dev.teymur.listeners;

import dev.teymur.HubPlugin;
import dev.teymur.utils.HubItemsUtil;
import dev.teymur.utils.MessageUtil;
import dev.teymur.utils.SpawnUtils;
import org.bukkit.Location;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.scheduler.BukkitRunnable;

public class DeathListener implements Listener {

    private final HubPlugin plugin;

    public DeathListener(HubPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onDeath(PlayerDeathEvent event) {
        Player player = event.getEntity();
        Location spawn = SpawnUtils.loadSpawn(plugin);
        if (spawn == null) return;

        new BukkitRunnable() {
            @Override
            public void run() {
                player.spigot().respawn();
                player.teleport(spawn);
                HubItemsUtil.giveHubItems(player);

                // Optional respawn sound
                String soundName = plugin.getConfig().getString("spawn-sound", "ENDERMAN_TELEPORT");
                try {
                    Sound sound = Sound.valueOf(soundName.toUpperCase());
                    player.playSound(player.getLocation(), sound, 1f, 1f);
                } catch (Exception ignored) {}

                // Send message to player on respawn
                String msg = plugin.getConfig().getString("spawn-teleported", "&aTeleported to spawn.");
                player.sendMessage(MessageUtil.color(msg));
            }
        }.runTaskLater(plugin, 1L);
    }
}
