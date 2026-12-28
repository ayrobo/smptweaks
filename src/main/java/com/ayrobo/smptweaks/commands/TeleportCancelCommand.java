package com.ayrobo.smptweaks.commands;

import com.ayrobo.smptweaks.teleport.TeleportHandler;
import com.mojang.brigadier.Command;
import com.mojang.brigadier.LiteralMessage;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import com.mojang.brigadier.tree.LiteralCommandNode;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.command.brigadier.Commands;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class TeleportCancelCommand {
    public static LiteralCommandNode<CommandSourceStack> createCommand() {
        return Commands.literal("teleportcancel")
                .requires(source -> source.getSender().hasPermission("smptweaks.teleportask"))
                .executes(TeleportCancelCommand::cancelTeleport)
                .build();
    }

    public static int cancelTeleport(@NotNull final CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        final Player executorPlayer = (Player) context.getSource().getExecutor();

        if (executorPlayer == null) {
            throw new SimpleCommandExceptionType(new LiteralMessage("Could not find command executor!")).create();
        }

        if (TeleportHandler.teleportRequests.remove(executorPlayer) == null) {
            throw new SimpleCommandExceptionType(new LiteralMessage("You have no pending requests!")).create();
        }

        executorPlayer.sendRichMessage("<green>Cancelled teleportation request.");

        return Command.SINGLE_SUCCESS;
    }
}
