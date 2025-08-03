package dev.teymur.listeners;

import dev.teymur.HubPlugin;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.CreatureSpawnEvent;

public class MobSpawnListener implements Listener {

    private final HubPlugin plugin;

    public MobSpawnListener(HubPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onMobSpawn(CreatureSpawnEvent event) {
        if (!plugin.getConfig().getBoolean("mob-spawn-prevention.enabled", true)) return;

        switch (event.getSpawnReason()) {
            case NATURAL:
            case CHUNK_GEN:
            case SPAWNER:
                event.setCancelled(true);
                break;
            default:
                break;
        }
    }
}
