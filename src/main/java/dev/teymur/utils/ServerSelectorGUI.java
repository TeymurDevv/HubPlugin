package dev.teymur.utils;

import dev.teymur.HubPlugin;
import dev.teymur.utils.MessageUtil;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.List;

public class ServerSelectorGUI {

    private final HubPlugin plugin;

    public ServerSelectorGUI(HubPlugin plugin) {
        this.plugin = plugin;
    }

    public void openGUI(Player player) {
        String title = plugin.getConfig().getString("server-selector.title", "&6Select a Server");
        int size = plugin.getConfig().getInt("server-selector.size", 27);
        if (size < 9 || size % 9 != 0) size = 27; // fallback to 27 if misconfigured

        Inventory gui = Bukkit.createInventory(null, size, MessageUtil.color(title));

        // Fill the inventory with a neutral item to hide empty slots
        Material fillerMat = Material.getMaterial(plugin.getConfig().getString("server-selector.filler-material", "STAINED_GLASS_PANE"));
        byte fillerData = (byte) plugin.getConfig().getInt("server-selector.filler-data", 15); // black
        ItemStack filler = new ItemStack(fillerMat, 1, fillerData);
        ItemMeta fillerMeta = filler.getItemMeta();
        if (fillerMeta != null) {
            fillerMeta.setDisplayName(" ");
            filler.setItemMeta(fillerMeta);
        }

        // Pre-fill all slots with filler
        for (int i = 0; i < size; i++) {
            gui.setItem(i, filler);
        }

        // Place items from config
        ConfigurationSection itemsSection = plugin.getConfig().getConfigurationSection("server-selector.items");
        if (itemsSection != null) {
            for (String key : itemsSection.getKeys(false)) {
                String path = "server-selector.items." + key;
                Material material = Material.getMaterial(plugin.getConfig().getString(path + ".material", "STONE"));
                int slot = plugin.getConfig().getInt(path + ".slot", 0);
                String name = plugin.getConfig().getString(path + ".name", key);
                List<String> lore = plugin.getConfig().getStringList(path + ".lore");

                if (material == null || slot < 0 || slot >= size) continue;

                ItemStack item = new ItemStack(material);
                ItemMeta meta = item.getItemMeta();
                if (meta != null) {
                    meta.setDisplayName(MessageUtil.color(name));
                    meta.setLore(MessageUtil.color(lore));
                    item.setItemMeta(meta);
                }

                gui.setItem(slot, item);
            }
        }

        player.openInventory(gui);
    }
}
