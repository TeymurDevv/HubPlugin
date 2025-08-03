package dev.teymur.listeners;

import dev.teymur.HubPlugin;
import dev.teymur.managers.ChatManager;
import dev.teymur.utils.MessageUtil;
import me.clip.placeholderapi.PlaceholderAPI;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.AsyncPlayerChatEvent;

public class ChatListener implements Listener {

    private final HubPlugin plugin;
    private final ChatManager chatManager;

    public ChatListener(HubPlugin plugin, ChatManager chatManager) {
        this.plugin = plugin;
        this.chatManager = chatManager;
    }

    @EventHandler
    public void onChat(AsyncPlayerChatEvent event) {
        Player player = event.getPlayer();

        if (!plugin.getConfig().getBoolean("chat.enabled")) return;

        // Player has toggled off chat
        if (chatManager.isChatToggled(player.getUniqueId())) {
            event.setCancelled(true);
            String msg = plugin.getConfig().getString("chat.toggled-off-message");
            player.sendMessage(MessageUtil.color(msg));
            return;
        }

        // Global mute is active and player doesn't have bypass permission
        if (chatManager.isGloballyMuted() && !player.hasPermission("hub.chat.bypassmute")) {
            event.setCancelled(true);
            String msg = plugin.getConfig().getString("chat.mute-message");
            player.sendMessage(MessageUtil.color(msg));
            return;
        }

        // Format and send chat message
        String format = plugin.getConfig().getString("chat.format");
        format = format.replace("%message%", event.getMessage());
        format = PlaceholderAPI.setPlaceholders(player, format);

        event.setFormat(MessageUtil.color(format));
    }
}
