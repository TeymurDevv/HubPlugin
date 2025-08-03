package dev.teymur.listeners;

import dev.teymur.utils.MessageUtil;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;

import java.util.HashSet;
import java.util.Set;

public class PlayerVisibilityListener implements Listener {

    private final Set<Player> hiddenPlayers = new HashSet<>();

    @EventHandler
    public void onToggle(PlayerInteractEvent event) {
        Player player = event.getPlayer();
        ItemStack item = event.getItem();

        if (item == null || item.getType() != Material.SLIME_BALL) return;
        if (item.getItemMeta() == null) return;

        String itemName = item.getItemMeta().getDisplayName();
        if (!itemName.contains("Toggle Players")) return;

        event.setCancelled(true);

        if (hiddenPlayers.contains(player)) {
            // Show players
            for (Player other : Bukkit.getOnlinePlayers()) {
                player.showPlayer(other);
            }
            hiddenPlayers.remove(player);
            player.sendMessage(MessageUtil.color("&aPlayers are now visible."));
        } else {
            // Hide players
            for (Player other : Bukkit.getOnlinePlayers()) {
                if (other != player) {
                    player.hidePlayer(other);
                }
            }
            hiddenPlayers.add(player);
            player.sendMessage(MessageUtil.color("&cPlayers are now hidden."));
        }
    }
}
