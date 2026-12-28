package com.ayrobo.smptweaks.commands;

import com.ayrobo.smptweaks.teleport.TeleportHandler;
import com.ayrobo.smptweaks.teleport.TeleportRequest;
import com.ayrobo.smptweaks.teleport.TeleportType;
import com.mojang.brigadier.Command;
import com.mojang.brigadier.LiteralMessage;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import com.mojang.brigadier.tree.LiteralCommandNode;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.command.brigadier.Commands;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class TeleportHereCommand {
    public static LiteralCommandNode<CommandSourceStack> createCommand() {
        return Commands.literal("teleporthere")
                .requires(source -> source.getSender().hasPermission("smptweaks.teleportask"))
                .then(Commands.argument("player", StringArgumentType.word())
                        .suggests((context, builder) -> {
                            final Player executorPlayer = (Player) context.getSource().getExecutor();
                            for (final Player player : Bukkit.getOnlinePlayers()) {
                                if (player != executorPlayer)
                                    builder.suggest(player.getName());
                            }
                            return builder.buildFuture();
                        })
                        .executes(TeleportHereCommand::requestTeleport))
                .build();
    }

    public static int requestTeleport(@NotNull final CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        final String desiredPlayerName = StringArgumentType.getString(context, "player");

        final Player desiredPlayer = Bukkit.getPlayer(desiredPlayerName);
        final Player executorPlayer = (Player) context.getSource().getExecutor();

        if (executorPlayer == null) {
            throw new SimpleCommandExceptionType(new LiteralMessage("Could not find command executor!")).create();
        }

        if (desiredPlayer == null) {
            throw new SimpleCommandExceptionType(new LiteralMessage("That player does not exist!")).create();
        }

        if (desiredPlayer == executorPlayer) {
            throw new SimpleCommandExceptionType(new LiteralMessage("You cannot teleport to yourself!")).create();
        }

        if (TeleportHandler.teleportRequests.get(executorPlayer) != null) {
            throw new SimpleCommandExceptionType(new LiteralMessage("You already sent a request!")).create();
        }

        TeleportHandler.teleportRequests.put(executorPlayer, new TeleportRequest(desiredPlayer, TeleportType.HERE));

        executorPlayer.sendRichMessage("<green>Sent a teleport request!");
        executorPlayer.sendRichMessage("<green>Type <gold>/teleportcancel <green>to cancel the request.");

        desiredPlayer.sendRichMessage("<gold>" + executorPlayer.getName() + " <green>wants to teleport to you!");
        desiredPlayer.sendRichMessage("<green>Type <gold>/teleportaccept " + executorPlayer.getName() + " <green>to accept the request.");

        return Command.SINGLE_SUCCESS;
    }
}
