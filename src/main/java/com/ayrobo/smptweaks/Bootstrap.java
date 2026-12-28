package com.ayrobo.smptweaks;

import com.ayrobo.smptweaks.commands.BaseCommand;
import com.ayrobo.smptweaks.commands.TeleportAcceptCommand;
import com.ayrobo.smptweaks.commands.TeleportAskCommand;
import com.ayrobo.smptweaks.commands.TeleportCancelCommand;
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
        });
    }

    @Override
    public JavaPlugin createPlugin(final PluginProviderContext context) {
        return new Plugin();
    }
}
