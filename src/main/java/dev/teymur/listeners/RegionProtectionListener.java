package dev.teymur.listeners;

import dev.teymur.HubPlugin;
import dev.teymur.utils.ProtectionUtil;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.event.player.PlayerPickupItemEvent;

public class RegionProtectionListener implements Listener {

    private final ProtectionUtil protectionUtil;

    public RegionProtectionListener(HubPlugin plugin) {
        this.protectionUtil = new ProtectionUtil(plugin);
    }

    @EventHandler public void onBreak(BlockBreakEvent event) { protectionUtil.handleBlockBreak(event); }
    @EventHandler public void onPlace(BlockPlaceEvent event) { protectionUtil.handleBlockPlace(event); }
    @EventHandler public void onDrop(PlayerDropItemEvent event) { protectionUtil.handleItemDrop(event); }
    @EventHandler public void onPickup(PlayerPickupItemEvent event) { protectionUtil.handleItemPickup(event); }
}
