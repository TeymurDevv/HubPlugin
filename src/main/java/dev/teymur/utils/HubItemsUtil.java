package dev.teymur.utils;

import dev.teymur.HubPlugin;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.List;

public class HubItemsUtil {

    private static HubPlugin plugin;

    // Call this once in your main class (onEnable)
    public static void init(HubPlugin hubPlugin) {
        plugin = hubPlugin;
    }

    @SuppressWarnings("unchecked")
    public static void giveHubItems(Player player) {
        player.getInventory().clear();

        List<?> itemList = plugin.getConfig().getList("hub-items");
        if (itemList == null || itemList.isEmpty()) return;

        for (Object obj : itemList) {
            if (!(obj instanceof java.util.Map)) continue;

            // Cast the map manually
            java.util.Map<String, Object> map = (java.util.Map<String, Object>) obj;

            String materialName = (String) map.getOrDefault("material", "AIR");
            String name = (String) map.getOrDefault("name", "");
            int slot = (map.get("slot") instanceof Integer) ? (int) map.get("slot") : 0;

            Material material = Material.matchMaterial(materialName.toUpperCase());
            if (material == null || slot < 0 || slot > 35) continue;

            ItemStack item = createItem(material, ChatColor.translateAlternateColorCodes('&', name));
            player.getInventory().setItem(slot, item);
        }

        player.updateInventory();
    }

    private static ItemStack createItem(Material material, String name) {
        ItemStack item = new ItemStack(material);
        ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            meta.setDisplayName(name);
            item.setItemMeta(meta);
        }
        return item;
    }
}
