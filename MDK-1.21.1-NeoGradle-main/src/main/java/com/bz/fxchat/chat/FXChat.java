package com.bz.fxchat.chat;

import com.bz.fxchat.chat.command.ChatCommand;
import com.bz.fxchat.chat.command.FXTeamCommand;
import com.bz.fxchat.chat.config.ChannelManager;
import com.bz.fxchat.chat.config.ModConfig;
import com.bz.fxchat.chat.teams.TeamConfig;
import com.mojang.logging.LogUtils;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import net.neoforged.neoforge.event.ServerChatEvent;
import org.slf4j.Logger;

@Mod(FXChat.MODID)
public class FXChat {

    public static final String MODID = "fxchat";
    public static final Logger LOGGER = LogUtils.getLogger();

    public FXChat() {
        // Registra a instância no EventBus do NeoForge
        NeoForge.EVENT_BUS.register(this);
        
        // Garante que as configurações e canais sejam carregados no início
        ModConfig.loadConfig();
        ChannelManager.loadChannels();
        TeamConfig.carregar();

        LOGGER.info("==================================");
        LOGGER.info(" FXChat iniciado com sucesso!");
        LOGGER.info("==================================");
    }

    @SubscribeEvent
    public void onRegisterCommands(RegisterCommandsEvent event) {
        // Recarrega os canais para garantir atualizações nos arquivos JSON
        ChannelManager.loadChannels();
        
        // Registra todos os comandos do mod no dispatcher do servidor
        ChatCommand.register(event.getDispatcher());
        FXTeamCommand.register(event.getDispatcher());
    }

    @SubscribeEvent
    public void onServerChat(ServerChatEvent event) {
        ServerPlayer player = event.getPlayer();
        String mensagem = event.getRawText();

        // Cancela a mensagem padrão do Vanilla
        event.setCanceled(true);

        // Pega o canal focado do jogador (padrão 'l' para local)
        String canalAtual = ChatCommand.CANAL_ATUAL_JOGADOR.getOrDefault(player.getUUID(), "l");

        // Envia a mensagem no canal atual
        ChatCommand.enviarMensagemCanal(player, canalAtual, mensagem);
    }
}