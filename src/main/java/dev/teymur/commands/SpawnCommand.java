package dev.teymur.commands;

import dev.teymur.HubPlugin;
import dev.teymur.utils.MessageUtil;
import dev.teymur.utils.SpawnUtils;
import org.bukkit.Location;
import org.bukkit.Sound;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.HashMap;
import java.util.UUID;

public class SpawnCommand implements CommandExecutor {

    private final HubPlugin plugin;
    private final HashMap<UUID, Long> cooldowns = new HashMap<>();

    public SpawnCommand(HubPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {

        if (!(sender instanceof Player)) {
            sender.sendMessage("Only players can use this command.");
            return true;
        }

        Player player = (Player) sender;

        // Cooldown
        long cooldown = plugin.getConfig().getLong("spawn-cooldown-seconds", 30);
        long lastUsed = cooldowns.getOrDefault(player.getUniqueId(), 0L);
        long now = System.currentTimeMillis();

        if ((now - lastUsed) < cooldown * 1000L) {
            long secondsLeft = (cooldown * 1000L - (now - lastUsed)) / 1000;
            player.sendMessage(MessageUtil.color("&cYou must wait " + secondsLeft + "s before using /spawn again."));
            return true;
        }

        cooldowns.put(player.getUniqueId(), now);

        // Teleport
        Location spawn = SpawnUtils.loadSpawn(plugin);
        if (spawn == null) {
            player.sendMessage(MessageUtil.color("&cSpawn location not set."));
            return true;
        }

        player.teleport(spawn);

        // Play configurable sound
        String soundName = plugin.getConfig().getString("spawn-sound", "ENDERMAN_TELEPORT");
        Sound sound;
        try {
            sound = Sound.valueOf(soundName.toUpperCase());
        } catch (IllegalArgumentException e) {
            sound = Sound.ENDERMAN_TELEPORT; // fallback
        }
        player.playSound(player.getLocation(), sound, 1f, 1f);

        player.sendMessage(MessageUtil.color("&aTeleported to spawn."));
        return true;
    }
}
