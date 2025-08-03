package dev.teymur.managers;

import dev.teymur.HubPlugin;
import org.bukkit.Bukkit;
import org.bukkit.World;
import org.bukkit.scheduler.BukkitRunnable;

public class TimeManager {

    private final HubPlugin plugin;

    public TimeManager(HubPlugin plugin) {
        this.plugin = plugin;
    }

    public void startAlwaysDayAndClearWeatherTask() {
        if (!plugin.getConfig().getBoolean("always-day-clear-weather", true)) return;

        new BukkitRunnable() {
            @Override
            public void run() {
                for (World world : Bukkit.getWorlds()) {
                    world.setTime(1000); // Set time to day (morning)
                    world.setGameRuleValue("doDaylightCycle", "false"); // Stop day-night cycle

                    world.setStorm(false);     // Clear any rain
                    world.setThundering(false); // Stop thunder
                    world.setWeatherDuration(1000000); // Long clear weather duration
                }
            }
        }.runTaskTimer(plugin, 0L, 600L); // Runs every 30 seconds (600 ticks)
    }
}
