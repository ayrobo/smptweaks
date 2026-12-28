package com.ayrobo.smptweaks.listeners;

import com.ayrobo.smptweaks.Plugin;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.EntityType;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.ExplosionPrimeEvent;

public class ExplosiveListener implements Listener {
    @EventHandler
    public void onExplode(ExplosionPrimeEvent event) {
        final EntityType entityType = event.getEntityType();
        final FileConfiguration config = Plugin.Instance.getConfig();

        switch (entityType) {
            case TNT_MINECART:
                if (config.getBoolean("allow-tnt")) {
                    float radius = (float) config.getDouble("tnt-minecart-radius");
                    event.setRadius(radius);
                } else {
                    event.setCancelled(true);
                }
                break;
            case TNT:
                if (!config.getBoolean("allow-tnt"))
                    event.setCancelled(true);
                break;
            case CREEPER:
                if (!config.getBoolean("allow-creeper-grief"))
                    event.setCancelled(true);
                break;
        }
    }
}
