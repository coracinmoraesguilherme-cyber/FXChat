package com.bz.fxchat.chat.command;

import com.bz.fxchat.chat.config.ChatChannel;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;

/** Slow mode por canal. Mute e congelamento são aplicados pelo FXCore, antes de a mensagem chegar aqui. */
public final class ChatGuard {
   private static final Map<UUID, Map<String, Long>> LAST_MESSAGE = new ConcurrentHashMap<>();

   private ChatGuard() {
   }

   /** Slow mode por canal (staff nível 2+ é isento). Retorna true se pode enviar agora. */
   public static boolean passesSlowMode(ServerPlayer player, ChatChannel canal) {
      if (canal.getSlow() <= 0.0 || player.hasPermissions(2)) {
         return true;
      }

      long now = System.currentTimeMillis();
      long waitMillis = (long)(canal.getSlow() * 1000.0);
      Map<String, Long> perChannel = LAST_MESSAGE.computeIfAbsent(player.getUUID(), k -> new ConcurrentHashMap<>());
      String key = canal.getCommand().toLowerCase();
      long last = perChannel.getOrDefault(key, 0L);
      if (now - last < waitMillis) {
         double remaining = (waitMillis - (now - last)) / 1000.0;
         player.sendSystemMessage(Component.literal(String.format("§c[Chat] Aguarde %.1fs para enviar outra mensagem neste canal!", remaining)));
         return false;
      }

      perChannel.put(key, now);
      return true;
   }

   public static void forget(UUID uuid) {
      LAST_MESSAGE.remove(uuid);
   }
}
