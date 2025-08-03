package dev.teymur.listeners;

import dev.teymur.HubPlugin;
import dev.teymur.utils.MessageUtil;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Sound;
import org.bukkit.World;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerMoveEvent;

public class AntiVoidListener implements Listener {

    private final HubPlugin plugin;

    public AntiVoidListener(HubPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onPlayerFall(PlayerMoveEvent event) {
        Player player = event.getPlayer();

        if (player.getLocation().getY() <= 0) {
            Location spawn = getSpawnLocation();
            if (spawn != null) {
                player.teleport(spawn);
                player.setFallDistance(0);
                player.playSound(spawn, Sound.ENDERMAN_TELEPORT, 1, 1);

                String msg = plugin.getConfig().getString("anti-void-message");
                if (msg != null) {
                    player.sendMessage(MessageUtil.parse(player, msg));
                }
            }
        }
    }

    private Location getSpawnLocation() {
        String worldName = plugin.getConfig().getString("spawn.world");
        double x = plugin.getConfig().getDouble("spawn.x");
        double y = plugin.getConfig().getDouble("spawn.y");
        double z = plugin.getConfig().getDouble("spawn.z");
        float yaw = (float) plugin.getConfig().getDouble("spawn.yaw");
        float pitch = (float) plugin.getConfig().getDouble("spawn.pitch");

        World world = Bukkit.getWorld(worldName);
        return (world != null) ? new Location(world, x, y, z, yaw, pitch) : null;
    }
}
