package com.ayrobo.smptweaks.commands;

import com.ayrobo.smptweaks.Plugin;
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

public class MessageCommand {
    public static LiteralCommandNode<CommandSourceStack> createCommand() {
        return Commands.literal("message")
                .requires(source -> source.getSender().hasPermission("smptweaks.message"))
                .then(Commands.argument("player", StringArgumentType.word())
                        .suggests(((context, builder) -> {
                            Player executorPlayer = (Player) context.getSource().getExecutor();
                            for (Player player : Bukkit.getOnlinePlayers()) {
                                if (player != executorPlayer) {
                                    builder.suggest(player.getName());
                                }
                            }
                            return builder.buildFuture();
                        }))
                        .then(Commands.argument("message", StringArgumentType.greedyString())
                                .executes(MessageCommand::message)))
                .build();
    }

    public static int message(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        Player executorPlayer = (Player) context.getSource().getExecutor();
        if (executorPlayer == null) {
            throw new SimpleCommandExceptionType(new LiteralMessage("Could not find command executor!")).create();
        }

        String desiredPlayerName = StringArgumentType.getString(context, "player");
        Player desiredPlayer = Bukkit.getPlayer(desiredPlayerName);
        if (desiredPlayer == null) {
            throw new SimpleCommandExceptionType(new LiteralMessage("That player does not exist!")).create();
        }

        if (desiredPlayer == executorPlayer) {
            throw new SimpleCommandExceptionType(new LiteralMessage("You cannot message yourself!")).create();
        }

        String message = StringArgumentType.getString(context, "message");
        executorPlayer.sendRichMessage("<aqua>[DM] <gray>" + executorPlayer.getName() + ": " + message);
        desiredPlayer.sendRichMessage("<aqua>[DM] <gray>" + executorPlayer.getName() + ": " + message);

        Plugin.playerChatDictionary.put(executorPlayer, desiredPlayer);
        Plugin.playerChatDictionary.put(desiredPlayer, executorPlayer);

        return Command.SINGLE_SUCCESS;
    }
}
