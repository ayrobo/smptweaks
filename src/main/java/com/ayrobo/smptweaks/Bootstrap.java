package com.ayrobo.smptweaks;

import com.ayrobo.smptweaks.commands.*;
import io.papermc.paper.plugin.bootstrap.BootstrapContext;
import io.papermc.paper.plugin.bootstrap.PluginBootstrap;
import io.papermc.paper.plugin.bootstrap.PluginProviderContext;
import io.papermc.paper.plugin.lifecycle.event.LifecycleEventManager;
import io.papermc.paper.plugin.lifecycle.event.types.LifecycleEvents;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.List;

public class Bootstrap implements PluginBootstrap {
    @Override
    public void bootstrap(BootstrapContext context) {
        final LifecycleEventManager<BootstrapContext> lifecycleManager = context.getLifecycleManager();
        lifecycleManager.registerEventHandler(LifecycleEvents.COMMANDS, event -> {
            event.registrar().register(BaseCommand.createCommand());
            event.registrar().register(TeleportAskCommand.createCommand(), List.of("tpask", "tpa"));
            event.registrar().register(TeleportAcceptCommand.createCommand(), List.of("tpaccept"));
            event.registrar().register(TeleportCancelCommand.createCommand(), List.of("tpcancel", "tpc"));
            event.registrar().register(TeleportHereCommand.createCommand(), List.of("tpaskhere", "tpahere"));
            event.registrar().register(MessageCommand.createCommand(), List.of("msg", "m", "pm", "dm"));
            event.registrar().register(ReplyCommand.createCommand(), List.of("r"));
            event.registrar().register(AFKCommand.createCommand(), List.of("away"));
        });
    }

    @Override
    public JavaPlugin createPlugin(final PluginProviderContext context) {
        return new Plugin();
    }
}
