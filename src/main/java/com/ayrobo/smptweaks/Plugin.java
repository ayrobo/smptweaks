package com.ayrobo.smptweaks;

import com.ayrobo.smptweaks.listeners.ExplosiveListener;
import com.ayrobo.smptweaks.listeners.PlayerListener;
import org.bukkit.entity.Player;
import org.bukkit.plugin.PluginManager;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.ArrayList;
import java.util.Dictionary;
import java.util.Hashtable;
import java.util.List;
import java.util.logging.Logger;

public class Plugin extends JavaPlugin {
    public static Plugin Instance;
    public Logger logger;

    public static Dictionary<Player, Player> playerChatDictionary = new Hashtable<>();
    public static List<Player> afkPlayers = new ArrayList<>();

    @Override
    public void onEnable() {
        Instance = this;
        saveDefaultConfig();

        final PluginManager pluginManager = getServer().getPluginManager();
        pluginManager.registerEvents(new ExplosiveListener(), this);
        pluginManager.registerEvents(new PlayerListener(), this);

        logger = getLogger();
        logger.info("Initialized SMPTweaks");
    }
}
