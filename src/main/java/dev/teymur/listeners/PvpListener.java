package dev.teymur.listeners;

import dev.teymur.HubPlugin;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class PvpListener implements Listener {

    private final HubPlugin plugin;

    public PvpListener(HubPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onDamage(EntityDamageByEntityEvent event) {
        if (!plugin.getConfig().getBoolean("hub-pvp-enabled", false)) {
            event.setCancelled(true);
        }
    }
}
