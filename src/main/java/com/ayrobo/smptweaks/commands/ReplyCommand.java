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
import org.bukkit.entity.Player;

public class ReplyCommand {
    public static LiteralCommandNode<CommandSourceStack> createCommand() {
        return Commands.literal("reply")
                .requires(source -> source.getSender().hasPermission("smptweaks.message"))
                .then(Commands.argument("message", StringArgumentType.greedyString())
                        .executes(ReplyCommand::reply))
                .build();
    }

    public static int reply(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        Player executorPlayer = (Player) context.getSource().getExecutor();
        if (executorPlayer == null) {
            throw new SimpleCommandExceptionType(new LiteralMessage("Could not find command executor!")).create();
        }

        Player desiredPlayer = Plugin.playerChatDictionary.get(executorPlayer);
        if (desiredPlayer == null) {
            throw new SimpleCommandExceptionType(new LiteralMessage("You didn't message anyone!")).create();
        }

        if (!desiredPlayer.isOnline()) {
            throw new SimpleCommandExceptionType(new LiteralMessage("That player is not online!")).create();
        }

        String message = StringArgumentType.getString(context, "message");
        desiredPlayer.sendRichMessage("<aqua>[DM] <gray>" + executorPlayer.getName() + ": " + message);
        executorPlayer.sendRichMessage("<aqua>[DM] <gray>" + executorPlayer.getName() + ": " + message);

        return Command.SINGLE_SUCCESS;
    }
}
