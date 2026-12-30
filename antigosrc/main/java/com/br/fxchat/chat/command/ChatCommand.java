package com.br.fxchat.chat.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.StringArgumentType;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;

public class ChatCommand {
    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        //registro /g (global chat)
        dispatcher.register(
            Commands.literal("g")
            .then(Commands.argument("mensagem", StringArgumentType.greedyString())
            .executes(context -> {
                ServerPlayer player = context.getSource().getPlayerOrException();
                String texto = StringArgumentType.getString(context, "mensagem");

                enviarGlobal(player, texto);
                return 1;
            }))
        );
        //registro do /l (local)
        dispatcher.register(
            Commands.literal("l")
            .then(Commands.argument("mensagem", StringArgumentType.greedyString())
            .executes(context -> {
                ServerPlayer player = context.getSource().getPlayerOrException();
                String texto = StringArgumentType.getString(context, "mensagem");

                enviarLocal(player, texto);
                return 1;
            }))
        );
    }
    private static void enviarGlobal(ServerPlayer player, String texto){
        String msg = "§c[G] §f" + player.getScoreboardName() + "§: §f" + texto;
        player.getServer().getPlayerList().broadcastSystemMessage(Component.literal(msg), false);
    }
    private static void enviarLocal(ServerPlayer player, String texto){
        double raio = 100.0;
        String msg = "§e[L] §f" + player.getScoreboardName() + "§8: §f" + texto;
        Component componente = Component.literal(msg);

        for (ServerPlayer proximo : player.serverLevel().players()){
            if (proximo.distanceToSqr(player) <= (raio * raio)) {
                proximo.sendSystemMessage(componente);
            }
        }
    }
}