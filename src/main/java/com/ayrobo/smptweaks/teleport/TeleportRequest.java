package com.ayrobo.smptweaks.teleport;

import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.NonNull;

public record TeleportRequest(@NotNull Player otherPlayer, @NotNull TeleportType teleportType) {
    public TeleportRequest(final @NonNull Player otherPlayer, final @NonNull TeleportType teleportType) {
        this.otherPlayer = otherPlayer;
        this.teleportType = teleportType;
    }
}
