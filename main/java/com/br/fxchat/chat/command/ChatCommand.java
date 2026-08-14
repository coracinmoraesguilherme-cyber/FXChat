package com.br.fxchat.chat.command;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.StringArgumentType;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;

public class ChatCommand {
    //guardar canal do jogador
    public static final Set<UUID> JOGADORES_NO_GLOBAL = new HashSet<>();
    //cores
    public static String formatarCores(String texto) {
        if (texto == null) return "";
        return texto.replaceAll("&([0-9a-fk-orA-FK-OR])", "§$1");
    }

    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        //registro /g (global chat)
        dispatcher.register(
            Commands.literal("g")
            .executes(context -> {
                ServerPlayer player = context.getSource().getPlayerOrException();
                JOGADORES_NO_GLOBAL.add(player.getUUID());
                player.sendSystemMessage(Component.literal("§aVocê agora está no canal §c[Global]§a!"));
                return 1;
            })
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
            .executes(context -> {
                ServerPlayer player = context.getSource().getPlayerOrException();
                JOGADORES_NO_GLOBAL.remove(player.getUUID());
                player.sendSystemMessage(Component.literal("§aVocê agora está no canal §c[LOCAL]§a!"));
                return 1;
            })
            .then(Commands.argument("mensagem", StringArgumentType.greedyString())
            .executes(context -> {
                ServerPlayer player = context.getSource().getPlayerOrException();
                String texto = StringArgumentType.getString(context, "mensagem");

                enviarLocal(player, texto);
                return 1;
            }))
        );
    }
    public static void enviarGlobal(ServerPlayer player, String texto){
        String mensagemColorida = formatarCores(texto);
        String msg = "§c[G] §f" + player.getScoreboardName() + "§: §f" + mensagemColorida;
        player.getServer().getPlayerList().broadcastSystemMessage(Component.literal(msg), false);
    }
    public static void enviarLocal(ServerPlayer player, String texto){
        double raio = 100.0;
        String mensagemColorida = formatarCores(texto);
        String msg = "§e[L] §f" + player.getScoreboardName() + "§8: §e" + mensagemColorida;
        Component componente = Component.literal(msg);

        for (ServerPlayer proximo : player.serverLevel().players()){
            if (proximo.distanceToSqr(player) <= (raio * raio)) {
                proximo.sendSystemMessage(componente);
            }
        }
    }
}