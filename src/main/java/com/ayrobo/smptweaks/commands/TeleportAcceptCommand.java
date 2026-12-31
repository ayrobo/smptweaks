package com.ayrobo.smptweaks.commands;

import com.ayrobo.smptweaks.teleport.TeleportHandler;
import com.ayrobo.smptweaks.teleport.TeleportRequest;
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

public class TeleportAcceptCommand {
    public static LiteralCommandNode<CommandSourceStack> createCommand() {
        return Commands.literal("teleportaccept")
                .requires(source -> source.getSender().hasPermission("smptweaks.teleportask"))
                .then(Commands.argument("player", StringArgumentType.word())
                        .suggests((context, builder) -> {
                            Player executorPlayer = (Player) context.getSource().getExecutor();
                            for (Player player : Bukkit.getOnlinePlayers()) {
                                if (player != executorPlayer)
                                    builder.suggest(player.getName());
                            }
                            return builder.buildFuture();
                        })
                        .executes(TeleportAcceptCommand::acceptTeleport))
                .build();
    }

    public static int acceptTeleport(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        String desiredPlayerName = StringArgumentType.getString(context, "player");

        Player desiredPlayer = Bukkit.getPlayer(desiredPlayerName);
        Player executorPlayer = (Player) context.getSource().getExecutor();
        if (executorPlayer == null) {
            throw new SimpleCommandExceptionType(new LiteralMessage("Could not find command executor!")).create();
        }

        if (desiredPlayer == null) {
            throw new SimpleCommandExceptionType(new LiteralMessage("That player does not exist!")).create();
        }

        TeleportRequest teleportRequest = TeleportHandler.requests.get(desiredPlayer);
        if (teleportRequest == null || teleportRequest.otherPlayer() != executorPlayer) {
            throw new SimpleCommandExceptionType(new LiteralMessage("That player didn't send a request!")).create();
        }

        switch (teleportRequest.teleportType()) {
            case TO:
                desiredPlayer.teleport(executorPlayer.getLocation());
                desiredPlayer.sendRichMessage("<green>Teleported to <gold>" + desiredPlayer.getName() + "<green>!");
                executorPlayer.sendRichMessage("<green>Accepted teleport request!");
                break;
            case HERE:
                executorPlayer.teleport(desiredPlayer.getLocation());
                executorPlayer.sendRichMessage("<green>Teleported to <gold>" + desiredPlayer.getName() + "<green>!");
                desiredPlayer.sendRichMessage("<gold>" + executorPlayer.getName() + " <green>accepted your teleport request!");
        }

        TeleportHandler.requests.remove(desiredPlayer);
        return Command.SINGLE_SUCCESS;
    }
}
