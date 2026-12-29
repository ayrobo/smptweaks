package com.ayrobo.smptweaks;

import com.ayrobo.smptweaks.commands.*;
import com.ayrobo.smptweaks.listeners.ExplosiveListener;
import com.ayrobo.smptweaks.listeners.PlayerListener;
import io.papermc.paper.plugin.lifecycle.event.types.LifecycleEvents;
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
        this.saveDefaultConfig();

        final PluginManager pluginManager = this.getServer().getPluginManager();
        pluginManager.registerEvents(new ExplosiveListener(), this);
        pluginManager.registerEvents(new PlayerListener(), this);

        this.getLifecycleManager().registerEventHandler(LifecycleEvents.COMMANDS, event -> {
            event.registrar().register(BaseCommand.createCommand());
            event.registrar().register(TeleportAskCommand.createCommand(), List.of("tpask", "tpa"));
            event.registrar().register(TeleportAcceptCommand.createCommand(), List.of("tpaccept"));
            event.registrar().register(TeleportCancelCommand.createCommand(), List.of("tpcancel", "tpc"));
            event.registrar().register(TeleportHereCommand.createCommand(), List.of("tpaskhere", "tpahere"));
            event.registrar().register(MessageCommand.createCommand(), List.of("msg", "m", "pm", "dm"));
            event.registrar().register(ReplyCommand.createCommand(), List.of("r"));
            event.registrar().register(AFKCommand.createCommand(), List.of("away"));
        });

        logger = this.getLogger();
        logger.info("Initialized SMPTweaks");
    }
}
