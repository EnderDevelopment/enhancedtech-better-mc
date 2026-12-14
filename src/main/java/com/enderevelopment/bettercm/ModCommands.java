package com.enderevelopment.bettercm;

import com.mojang.brigadier.Command;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;

public final class ModCommands {
    private ModCommands() {
    }

    public static void init() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) ->
                dispatcher.register(Commands.literal("bettercm").executes(context -> {
                    context.getSource().sendSuccess(() -> Component.literal(
                            "BetterCM Core is loaded: cooking and tech content for the BetterMC revival pack."),
                            false);
                    return Command.SINGLE_SUCCESS;
                })));
    }
}
