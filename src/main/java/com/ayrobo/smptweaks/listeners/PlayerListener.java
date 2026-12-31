package com.ayrobo.smptweaks.listeners;

import com.ayrobo.smptweaks.Plugin;
import com.ayrobo.smptweaks.teleport.TeleportHandler;
import com.ayrobo.smptweaks.teleport.TeleportRequest;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;

public class PlayerListener implements Listener {
    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        int autoRestartScheduleId = Plugin.Schedules.get("auto-restart");
        if (autoRestartScheduleId != 0) {
            Bukkit.getScheduler().cancelTask(autoRestartScheduleId);
            Plugin.Schedules.remove("auto-restart");
            Plugin.Instance.getLogger().info("Aborting restart! (player joined)");
        }
    }

    @EventHandler
    public void onLeave(PlayerQuitEvent event) {
        Player leftPlayer = event.getPlayer();
        if (TeleportHandler.requests.remove(leftPlayer) != null) {
            Plugin.Instance.getLogger().info("Removed " + leftPlayer.getName() + "'s teleport request (left the game)");
        }

        for (Player onlinePlayer : Bukkit.getOnlinePlayers()) {
            TeleportRequest teleportRequest = TeleportHandler.requests.get(onlinePlayer);
            if (teleportRequest != null && teleportRequest.otherPlayer() == leftPlayer) {
                TeleportHandler.requests.remove(onlinePlayer);
                Plugin.Instance.getLogger().info("Removed " + onlinePlayer.getName() + "'s teleport request (desired player left the game)");
            }
        }

        if (Bukkit.getServer().getOnlinePlayers().size() == 1 &&
                Plugin.Instance.getConfig().getBoolean("auto-restart.enabled") &&
                Plugin.Schedules.get("auto-restart") == null) {
            long ticks = Plugin.Instance.getConfig().getLong("auto-restart.ticks");
            if (ticks <= 0L) {
                Plugin.Instance.getLogger().warning("Auto restart ticks is 0 or less! Using default value (5 minutes)...");
                ticks = 12000L;
            }

            Plugin.Instance.getLogger().info(String.format("Restarting server in %d seconds...", Math.floorDiv(ticks, 20)));
            Plugin.Schedules.put("auto-restart", Bukkit.getScheduler().scheduleSyncDelayedTask(Plugin.Instance, () -> {
                Plugin.Instance.getLogger().info("Restarting server! (auto restart)");
                Bukkit.getServer().restart();
            }, ticks));
        }
    }
}
