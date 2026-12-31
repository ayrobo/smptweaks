package com.ayrobo.smptweaks;

import com.ayrobo.smptweaks.commands.*;
import com.ayrobo.smptweaks.listeners.ExplosiveListener;
import com.ayrobo.smptweaks.listeners.PlayerListener;
import io.papermc.paper.plugin.lifecycle.event.types.LifecycleEvents;
import org.bukkit.entity.Player;
import org.bukkit.plugin.PluginManager;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.Dictionary;
import java.util.Hashtable;
import java.util.List;

public class Plugin extends JavaPlugin {
    public static Plugin Instance;

    public static Dictionary<Player, Player> MessageDictionary = new Hashtable<>();
    public static Dictionary<String, Integer> Schedules = new Hashtable<>();

    @Override
    public void onEnable() {
        Instance = this;
        saveDefaultConfig();

        PluginManager pluginManager = getServer().getPluginManager();
        pluginManager.registerEvents(new ExplosiveListener(), this);
        pluginManager.registerEvents(new PlayerListener(), this);

        getLifecycleManager().registerEventHandler(LifecycleEvents.COMMANDS, event -> {
            event.registrar().register(BaseCommand.createCommand());
            event.registrar().register(TeleportAskCommand.createCommand(), List.of("tpask", "tpa"));
            event.registrar().register(TeleportAcceptCommand.createCommand(), List.of("tpaccept"));
            event.registrar().register(TeleportCancelCommand.createCommand(), List.of("tpcancel", "tpc"));
            event.registrar().register(TeleportHereCommand.createCommand(), List.of("tpaskhere", "tpahere"));
            event.registrar().register(MessageCommand.createCommand(), List.of("msg", "m", "dm"));
            event.registrar().register(ReplyCommand.createCommand(), List.of("r"));
        });

        getLogger().info("Initialized SMP Tweaks!");
    }
}
