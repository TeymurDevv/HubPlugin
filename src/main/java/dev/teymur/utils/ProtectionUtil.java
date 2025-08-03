package dev.teymur.utils;

import dev.teymur.HubPlugin;
import org.bukkit.entity.Player;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.FoodLevelChangeEvent;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.event.player.PlayerPickupItemEvent;

public class ProtectionUtil {

    private final HubPlugin plugin;

    public ProtectionUtil(HubPlugin plugin) {
        this.plugin = plugin;
    }

    public void handleFallDamage(EntityDamageEvent event) {
        if (plugin.getConfig().getBoolean("prevent-fall-damage", true)) {
            if (event.getEntity() instanceof Player && event.getCause() == EntityDamageEvent.DamageCause.FALL) {
                event.setCancelled(true);
            }
        }
    }

    public void handleHungerLoss(FoodLevelChangeEvent event) {
        if (plugin.getConfig().getBoolean("prevent-hunger-loss", true)) {
            if (event.getEntity() instanceof Player) {
                event.setCancelled(true);
            }
        }
    }

    public void handleBlockBreak(BlockBreakEvent event) {
        if (plugin.getConfig().getBoolean("region-protect", true)) {
            event.setCancelled(true);
        }
    }

    public void handleBlockPlace(BlockPlaceEvent event) {
        if (plugin.getConfig().getBoolean("region-protect", true)) {
            event.setCancelled(true);
        }
    }

    public void handleItemDrop(PlayerDropItemEvent event) {
        if (plugin.getConfig().getBoolean("region-protect", true)) {
            event.setCancelled(true);
        }
    }

    public void handleItemPickup(PlayerPickupItemEvent event) {
        if (plugin.getConfig().getBoolean("region-protect", true)) {
            event.setCancelled(true);
        }
    }
}
