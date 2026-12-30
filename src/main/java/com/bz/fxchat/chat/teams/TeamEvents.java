package com.bz.fxchat.chat.teams;

import com.bz.fxchat.chat.FXChat;
import net.neoforged.neoforge.event.server.ServerStoppingEvent;
import java.util.UUID;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerEvent.PlayerLoggedInEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent.PlayerLoggedOutEvent;

@EventBusSubscriber(modid = FXChat.MODID)
public class TeamEvents {
   /** Quem foi removido do time enquanto estava offline recebe o aviso ao entrar. */
   @SubscribeEvent
   public static void onLogin(PlayerLoggedInEvent event) {
      if (event.getEntity() instanceof ServerPlayer player) {
         UUID uuid = player.getUUID();
         boolean changed = false;

         for (TeamData team : TeamManager.getAllTeams()) {
            String reason = team.offlineKicks.remove(uuid);
            if (reason != null) {
               changed = true;
               player.sendSystemMessage(Component.literal("§c[FXChat] Enquanto você estava fora, foi removido do time " + team.name + ". Motivo: §f" + reason));
            }
         }

         if (changed) {
            TeamManager.save();
         }
      }
   }

   @SubscribeEvent
   public static void onServerStopping(ServerStoppingEvent event) {
      TeamManager.flush();
   }

   @SubscribeEvent
   public static void onLogout(PlayerLoggedOutEvent event) {
      TeamManager.removeInvite(event.getEntity().getUUID());
   }
}
