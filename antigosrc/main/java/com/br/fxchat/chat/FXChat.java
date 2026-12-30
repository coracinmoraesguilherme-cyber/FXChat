package com.br.fxchat.chat;

import com.br.fxchat.chat.command.ChatCommand;
import com.mojang.logging.LogUtils;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import org.slf4j.Logger;

@Mod(FXChat.MODID)
public class FXChat {

    public static final String MODID = "fxchat";
    public static final Logger LOGGER = LogUtils.getLogger();

    public FXChat() {
        NeoForge.EVENT_BUS.register(this);
 //       ConfigManager.load();

        LOGGER.info("==================================");
        LOGGER.info(" FXChat carregado!");
        LOGGER.info("==================================");
    }

    @SubscribeEvent
    public void registerCommands(RegisterCommandsEvent event) {

        ChatCommand.register(event.getDispatcher());
    }
}