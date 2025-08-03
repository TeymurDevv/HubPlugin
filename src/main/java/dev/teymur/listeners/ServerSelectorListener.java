package dev.teymur.listeners;

import com.avaje.ebeaninternal.server.core.Message;
import dev.teymur.HubPlugin;
import dev.teymur.utils.MessageUtil;
import dev.teymur.utils.ServerSelectorGUI;
import org.bukkit.Material;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;

public class ServerSelectorListener implements Listener {

    private final HubPlugin plugin;
    private final ServerSelectorGUI gui;

    public ServerSelectorListener(HubPlugin plugin) {
        this.plugin = plugin;
        this.gui = new ServerSelectorGUI(plugin);
    }

    @EventHandler
    public void onCompassUse(PlayerInteractEvent event) {
        Player player = event.getPlayer();
        ItemStack item = event.getItem();

        if (item != null && item.getType() == Material.COMPASS) {
            if (item.getItemMeta() != null && item.getItemMeta().getDisplayName().contains("Server Selector")) {
                event.setCancelled(true);
                gui.openGUI(player);
            }
        }
    }

    @EventHandler
    public void onInventoryClick(InventoryClickEvent event) {
        String guiTitle = MessageUtil.color(plugin.getConfig().getString("server-selector.title", "&6Select a Server"));
        if (!event.getView().getTitle().equals(guiTitle)) return;

        event.setCancelled(true);

        Player player = (Player) event.getWhoClicked();
        ItemStack clicked = event.getCurrentItem();
        if (clicked == null || clicked.getType() == Material.AIR || clicked.getItemMeta() == null) return;

        String clickedName = clicked.getItemMeta().getDisplayName();

        ConfigurationSection itemsSection = plugin.getConfig().getConfigurationSection("server-selector.items");
        if (itemsSection == null) return;

        for (String key : itemsSection.getKeys(false)) {
            String expectedName = MessageUtil.color(plugin.getConfig().getString("server-selector.items." + key + ".name"));
            if (clickedName.equals(expectedName)) {
                String command = plugin.getConfig().getString("server-selector.items." + key + ".command");
                player.closeInventory();
                player.performCommand(command);
                return;
            }
        }
    }
}
