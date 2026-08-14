package com.br.fxchat.chat;

import com.br.fxchat.chat.command.ChatCommand;
import com.br.fxchat.chat.config.ChannelManager;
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
        NeoForge.EVENT_BUS.register(this);
        ChannelManager.loadChannels();

        LOGGER.info("==================================");
        LOGGER.info(" FXChat carregado!");
        LOGGER.info("==================================");
    }

    @SubscribeEvent
    public void registerCommands(RegisterCommandsEvent event) {

        ChatCommand.register(event.getDispatcher());
    }
    //cancela chat padrão
    @SubscribeEvent
    public void onServerChat(ServerChatEvent event){
        ServerPlayer player = event.getPlayer();
        String mensagem = event.getRawText();
        //cancela envio pdrão do mine
        event.setCanceled(true);
        //verifica o canal travado
        String canalAtual = ChatCommand.CANAL_ATUAL_JOGADOR.getOrDefault(player.getUUID(), "l");
        ChatCommand.enviarMensagemCanal(player, canalAtual, mensagem);
    }
}