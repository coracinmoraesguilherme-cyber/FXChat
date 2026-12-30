package com.bz.fxchat.chat;

import com.bz.fxchat.chat.command.ChatCommand;
import com.bz.fxchat.chat.command.ChatGuard;
import com.bz.fxchat.chat.command.FXTeamCommand;
import com.bz.fxchat.chat.command.TeamChatCommand;
import com.bz.fxchat.chat.command.TeamExtraCommands;
import com.bz.fxchat.chat.config.ChannelManager;
import com.bz.fxchat.chat.config.ModConfig;
import com.bz.fxchat.chat.teams.TeamManager;
import com.mojang.logging.LogUtils;
import java.util.UUID;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import net.neoforged.neoforge.event.ServerChatEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import org.slf4j.Logger;

@Mod(FXChat.MODID)
public class FXChat {

    public static final String MODID = "fxchat";
    public static final Logger LOGGER = LogUtils.getLogger();

    public FXChat() {
        NeoForge.EVENT_BUS.register(this);
        ModConfig.loadConfig();
        ChannelManager.loadChannels();
        TeamManager.init();
        LOGGER.info("FXChat carregado!");
    }

    @SubscribeEvent
    public void onRegisterCommands(RegisterCommandsEvent event) {
        ChannelManager.loadChannels();
        ChatCommand.register(event.getDispatcher());
        FXTeamCommand.register(event.getDispatcher());
        TeamExtraCommands.register(event.getDispatcher());
        TeamChatCommand.register(event.getDispatcher());
    }

    // Se o FXCore cancelar o evento (mute ou congelamento), este método não é chamado.
    @SubscribeEvent
    public void onServerChat(ServerChatEvent event) {
        event.setCanceled(true);
        ServerPlayer player = event.getPlayer();
        String canalAtual = ChatCommand.CANAL_ATUAL_JOGADOR.getOrDefault(player.getUUID(), "l");
        ChatCommand.enviarMensagemCanal(player, canalAtual, event.getRawText());
    }

    @SubscribeEvent
    public void onPlayerLogout(PlayerEvent.PlayerLoggedOutEvent event) {
        UUID uuid = event.getEntity().getUUID();
        ChatGuard.forget(uuid);
        ChatCommand.CANAL_ATUAL_JOGADOR.remove(uuid);
        ChatCommand.ULTIMA_CONVERSA.remove(uuid);
    }
}
