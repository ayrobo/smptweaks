package com.ayrobo.smptweaks.commands;

import com.ayrobo.smptweaks.Plugin;
import com.mojang.brigadier.Command;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.tree.LiteralCommandNode;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.command.brigadier.Commands;

public class BaseCommand {
    public static LiteralCommandNode<CommandSourceStack> createCommand() {
        return Commands.literal("smptweaks")
                .requires(source -> source.getSender().hasPermission("smptweaks.configuration"))
                .then(Commands.literal("reload").executes(BaseCommand::reload))
                .build();
    }

    public static int reload(CommandContext<CommandSourceStack> context) {
        Plugin.Instance.reloadConfig();
        context.getSource().getSender().sendRichMessage("<green>Reloaded configuration.");
        return Command.SINGLE_SUCCESS;
    }
}
