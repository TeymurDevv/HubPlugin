package dev.teymur.listeners;

import dev.teymur.HubPlugin;
import dev.teymur.utils.PlayerUtils;
import dev.teymur.utils.ProtectionUtil;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.FoodLevelChangeEvent;
import org.bukkit.event.player.PlayerJoinEvent;

public class PlayerProtectionListener implements Listener {

    private final ProtectionUtil protectionUtil;
    private final HubPlugin plugin;

    public PlayerProtectionListener(HubPlugin plugin) {
        this.plugin = plugin;
        this.protectionUtil = new ProtectionUtil(plugin);
    }

    @EventHandler
    public void onFallDamage(EntityDamageEvent event) {
        protectionUtil.handleFallDamage(event);
    }

    @EventHandler
    public void onHungerLoss(FoodLevelChangeEvent event) {
        protectionUtil.handleHungerLoss(event);
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        if (plugin.getConfig().getBoolean("force-adventure-mode", true)) {
            PlayerUtils.setAdventureMode(event.getPlayer());
        }
    }
}
