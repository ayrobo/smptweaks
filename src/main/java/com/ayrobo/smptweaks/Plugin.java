package com.ayrobo.smptweaks;

import com.ayrobo.smptweaks.listeners.ExplosiveListener;
import com.ayrobo.smptweaks.listeners.PlayerListener;
import org.bukkit.plugin.PluginManager;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.logging.Logger;

public class Plugin extends JavaPlugin {
    public static Plugin Instance;
    public Logger logger;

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
