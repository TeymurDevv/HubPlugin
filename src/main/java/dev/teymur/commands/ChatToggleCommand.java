package dev.teymur.commands;

import dev.teymur.managers.ChatManager;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class ChatToggleCommand implements CommandExecutor {

    private final ChatManager chatManager;

    public ChatToggleCommand(ChatManager chatManager) {
        this.chatManager = chatManager;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) return true;

        Player player = (Player) sender;

        chatManager.toggleChat(player.getUniqueId());
        boolean isToggled = chatManager.isChatToggled(player.getUniqueId());
        player.sendMessage(isToggled ? "§eChat disabled." : "§aChat enabled.");
        return true;
    }
}
