package com.ayrobo.smptweaks.commands;

import com.ayrobo.smptweaks.Plugin;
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

public class AFKCommand {
    public static LiteralCommandNode<CommandSourceStack> createCommand() {
        return Commands.literal("afk")
                .requires(source -> source.getSender().hasPermission("smptweaks.afk"))
                .executes(AFKCommand::afk)
                .build();
    }

    public static int afk(@NotNull final CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        final Player executorPlayer = (Player) context.getSource().getExecutor();
        if (executorPlayer == null) {
            throw new SimpleCommandExceptionType(new LiteralMessage("Could not find command executor!")).create();
        }

        if (executorPlayer.getVelocity().length() > 0.1) {
            throw new SimpleCommandExceptionType(new LiteralMessage("You are moving!")).create();
        }

        if (Plugin.afkPlayers.contains(executorPlayer)) {
            executorPlayer.sendRichMessage("<green>You are still AFK.");
        } else {
            executorPlayer.sendRichMessage("<green>You are now AFK.");
            Plugin.afkPlayers.add(executorPlayer);
        }

        return Command.SINGLE_SUCCESS;
    }
}
