package com.ayrobo.smptweaks.listeners;

import com.ayrobo.smptweaks.Plugin;
import com.ayrobo.smptweaks.teleport.TeleportHandler;
import com.ayrobo.smptweaks.teleport.TeleportRequest;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerQuitEvent;

public class PlayerListener implements Listener {
    @EventHandler
    public void onLeave(PlayerQuitEvent event) {
        Player leftPlayer = event.getPlayer();
        if (TeleportHandler.teleportRequests.remove(leftPlayer) != null) {
            Plugin.Instance.logger.info("Removed " + leftPlayer.getName() + "'s teleport request (left the game)");
        }

        for (Player onlinePlayer : Bukkit.getOnlinePlayers()) {
            TeleportRequest teleportRequest = TeleportHandler.teleportRequests.get(onlinePlayer);
            if (teleportRequest != null && teleportRequest.otherPlayer() == leftPlayer) {
                TeleportHandler.teleportRequests.remove(onlinePlayer);
                Plugin.Instance.logger.info("Removed " + onlinePlayer.getName() + "'s teleport request (desired player left the game)");
            }
        }
    }
}
