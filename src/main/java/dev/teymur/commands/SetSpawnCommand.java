package dev.teymur.commands;

import dev.teymur.HubPlugin;
import dev.teymur.utils.ConfigUtil;
import dev.teymur.utils.MessageUtil;
import dev.teymur.utils.SpawnUtils;
import org.bukkit.Location;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class SetSpawnCommand implements CommandExecutor {

    private final HubPlugin plugin;

    public SetSpawnCommand(HubPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {

        if (!(sender instanceof Player)) {
            sender.sendMessage(MessageUtil.color("&cOnly players can use this command."));
            return true;
        }

        Player player = (Player) sender;

        if (!player.hasPermission("hub.setspawn")) {
            player.sendMessage(ConfigUtil.getColoredString(
                    plugin.getConfig(), "no-permission", "&cYou don't have permission to do that."));
            return true;
        }

        Location loc = player.getLocation();
        SpawnUtils.saveSpawn(plugin, loc);

        player.sendMessage(ConfigUtil.getColoredString(
                plugin.getConfig(), "spawn-set", "&aSpawn location saved!"));

        return true;
    }
}
