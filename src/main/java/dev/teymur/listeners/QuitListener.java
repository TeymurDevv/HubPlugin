package dev.teymur.listeners;

import dev.teymur.HubPlugin;
import dev.teymur.utils.MessageUtil;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerQuitEvent;

public class QuitListener implements Listener {

    private final HubPlugin plugin;

    public QuitListener(HubPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        String msg = plugin.getConfig().getString("quit-message", "&c%player% left the hub.");
        msg = MessageUtil.parse(event.getPlayer(), msg);
        event.setQuitMessage(msg);
    }
}
