package com.ayrobo.smptweaks.teleport;

import org.bukkit.entity.Player;

public record TeleportRequest(Player otherPlayer, TeleportType teleportType) { }
