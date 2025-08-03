package dev.teymur;

import dev.teymur.commands.*;
import dev.teymur.listeners.*;
import dev.teymur.managers.AFKManager;
import dev.teymur.managers.ChatManager;
import dev.teymur.managers.TimeManager;

import dev.teymur.utils.HubItemsUtil;
import me.clip.placeholderapi.PlaceholderAPI;
import net.milkbowl.vault.economy.Economy;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.plugin.RegisteredServiceProvider;
import org.bukkit.plugin.java.JavaPlugin;

public class HubPlugin extends JavaPlugin {

    private Economy economy;
    private ChatManager chatManager;

    @Override
    public void onEnable() {
        saveDefaultConfig();

        // Initialize managers
        chatManager = new ChatManager(); // ✅ Fix: assign to the field, not create a new local variable

        // Register commands
        if (getCommand("hp") != null)
            getCommand("hp").setExecutor(new HpCommand(this));
        if (getCommand("setspawn") != null)
            getCommand("setspawn").setExecutor(new SetSpawnCommand(this));
        if (getCommand("spawn") != null)
            getCommand("spawn").setExecutor(new SpawnCommand(this));
        if (getCommand("chattoggle") != null)
            getCommand("chattoggle").setExecutor(new ChatToggleCommand(chatManager));
        if (getCommand("chatmute") != null)
            getCommand("chatmute").setExecutor(new ChatMuteCommand(chatManager));
        if (getCommand("chatclear") != null)
            getCommand("chatclear").setExecutor(new ChatClearCommand());

        // Register event listeners
        getServer().getPluginManager().registerEvents(new JoinListener(this), this);
        getServer().getPluginManager().registerEvents(new QuitListener(this), this);
        getServer().getPluginManager().registerEvents(new DeathListener(this), this);
        getServer().getPluginManager().registerEvents(new PvpListener(this), this);
        getServer().getPluginManager().registerEvents(new RegionProtectionListener(this), this);
        getServer().getPluginManager().registerEvents(new PlayerProtectionListener(this), this);
        getServer().getPluginManager().registerEvents(new LaunchPadListener(this), this);
        getServer().getPluginManager().registerEvents(new PlayerVisibilityListener(), this);
        getServer().getPluginManager().registerEvents(new ServerSelectorListener(this), this);
        getServer().getPluginManager().registerEvents(new DoubleJumpListener(this), this);
        getServer().getPluginManager().registerEvents(new AntiVoidListener(this), this);
        getServer().getPluginManager().registerEvents(new ChatListener(this, chatManager), this);
        getServer().getPluginManager().registerEvents(new MobSpawnListener(this), this);
        HubItemsUtil.init(this);

        // Time Manager
        TimeManager timeManager = new TimeManager(this);
        timeManager.startAlwaysDayAndClearWeatherTask();

        // AFK Manager
        AFKManager afkManager = new AFKManager(this);
        getServer().getPluginManager().registerEvents(afkManager, this);
        afkManager.startAFKCheckTask();

        // Vault setup
        if (!setupEconomy()) {
            getLogger().warning("Vault not found or no economy plugin hooked. Economy features will not work.");
        } else {
            getLogger().info("Vault hooked successfully.");
        }

        // PlaceholderAPI setup
        if (isPapiAvailable()) {
            getLogger().info("PlaceholderAPI detected. Placeholders will be parsed.");
        } else {
            getLogger().warning("PlaceholderAPI not found. Placeholder support disabled.");
        }

        getLogger().info("HubPlugin has been enabled!");
    }

    @Override
    public void onDisable() {
        getLogger().info("HubPlugin has been disabled.");
    }

    // Vault setup
    private boolean setupEconomy() {
        if (getServer().getPluginManager().getPlugin("Vault") == null) {
            return false;
        }

        RegisteredServiceProvider<Economy> rsp = getServer().getServicesManager().getRegistration(Economy.class);
        if (rsp == null) {
            return false;
        }

        economy = rsp.getProvider();
        return economy != null;
    }

    // Check if PlaceholderAPI is available
    public boolean isPapiAvailable() {
        return Bukkit.getPluginManager().isPluginEnabled("PlaceholderAPI");
    }

    // Get the hooked economy
    public Economy getEconomy() {
        return economy;
    }

    // Parse placeholders using PAPI
    public String parsePlaceholders(Player player, String message) {
        if (isPapiAvailable()) {
            return PlaceholderAPI.setPlaceholders(player, message);
        }
        return message;
    }

    // Send colored, placeholder-parsed message
    public void sendParsedMessage(Player player, String rawMessage) {
        String parsed = ChatColor.translateAlternateColorCodes('&', parsePlaceholders(player, rawMessage));
        player.sendMessage(parsed);
    }

    // Get ChatManager
    public ChatManager getChatManager() {
        return chatManager;
    }
}
