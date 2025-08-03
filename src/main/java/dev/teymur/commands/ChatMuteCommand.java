package dev.teymur.commands;

import dev.teymur.managers.ChatManager;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;

public class ChatMuteCommand implements CommandExecutor {

    private final ChatManager chatManager;

    public ChatMuteCommand(ChatManager chatManager) {
        this.chatManager = chatManager;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!sender.hasPermission("hub.chat.mute")) {
            sender.sendMessage("§cNo permission.");
            return true;
        }

        boolean muted = !chatManager.isGloballyMuted();
        chatManager.setGloballyMuted(muted);

        sender.sendMessage(muted ? "§cChat is now muted." : "§aChat is now unmuted.");
        return true;
    }
}
