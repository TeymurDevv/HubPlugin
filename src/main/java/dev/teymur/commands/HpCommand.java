package dev.teymur.commands;

import dev.teymur.HubPlugin;
import dev.teymur.utils.ConfigUtil;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;

public class HpCommand implements CommandExecutor {

    private final HubPlugin plugin;

    public HpCommand(HubPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {

        if (args.length == 1 && args[0].equalsIgnoreCase("reload")) {
            if (!sender.hasPermission("hub.reload")) {
                sender.sendMessage(ConfigUtil.getColoredString(
                        plugin.getConfig(), "no-permission", "&cYou don't have permission to do that."));
                return true;
            }

            plugin.reloadConfig();
            sender.sendMessage(ConfigUtil.getColoredString(
                    plugin.getConfig(), "config-reloaded", "&aHub configuration reloaded."));
            return true;
        }

        // Default info
        sender.sendMessage(ConfigUtil.getColoredString(
                plugin.getConfig(), "developer-info", "&bHubPlugin &7developed by &bTeymur"));
        return true;
    }
}
