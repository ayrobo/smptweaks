package com.ayrobo.smptweaks.listeners;

import com.ayrobo.smptweaks.Plugin;
import com.ayrobo.smptweaks.teleport.TeleportHandler;
import com.ayrobo.smptweaks.teleport.TeleportRequest;
import org.bukkit.Bukkit;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.jetbrains.annotations.NotNull;

public class PlayerListener implements Listener {
    @EventHandler
    public void onLeave(@NotNull final PlayerQuitEvent event) {
        final Player leftPlayer = event.getPlayer();
        if (TeleportHandler.teleportRequests.remove(leftPlayer) != null) {
            Plugin.Instance.logger.info("Removed " + leftPlayer.getName() + "'s teleport request (left the game)");
        }

        for (final Player onlinePlayer : Bukkit.getOnlinePlayers()) {
            final TeleportRequest teleportRequest = TeleportHandler.teleportRequests.get(onlinePlayer);
            if (teleportRequest != null && teleportRequest.otherPlayer() == leftPlayer) {
                TeleportHandler.teleportRequests.remove(onlinePlayer);
                Plugin.Instance.logger.info("Removed " + onlinePlayer.getName() + "'s teleport request (desired player left the game)");
            }
        }
    }

    @EventHandler
    public void onMove(@NotNull final PlayerMoveEvent event) {
        final Player player = event.getPlayer();
        if (Plugin.afkPlayers.contains(player)) {
            Plugin.afkPlayers.remove(player);
            player.sendRichMessage("<green>You are no longer AFK.");
        }
    }

    @EventHandler
    public void onHit(@NotNull final EntityDamageEvent event) {
        final Entity entity = event.getEntity();
        if (entity instanceof Player player && Plugin.afkPlayers.contains(player)) {
            event.setCancelled(true);
        }
    }
}
