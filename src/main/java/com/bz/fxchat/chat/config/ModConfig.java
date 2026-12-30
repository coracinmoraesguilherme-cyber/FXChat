package com.bz.fxchat.chat.config;

import com.bz.fxchat.chat.FXChat;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import net.neoforged.fml.loading.FMLPaths;

/** Opções dos times, em config/fxcore/fxteam.json. */
public class ModConfig {
   private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
   private static final File CONFIG_DIR = FMLPaths.CONFIGDIR.get().resolve("fxcore").toFile();
   private static final File CONFIG_FILE = new File(CONFIG_DIR, "fxteam.json");
   public static Data DATA = new Data();

   public static class Data {
      public int teamMaxMembers = 0; // 0 = sem limite
      public int teamInviteExpireSeconds = 60;
   }

   public static void loadConfig() {
      try {
         if (CONFIG_FILE.exists()) {
            Data loaded = GSON.fromJson(Files.readString(CONFIG_FILE.toPath(), StandardCharsets.UTF_8), Data.class);
            if (loaded != null) {
               DATA = loaded;
            }
         } else {
            importFromCore();
            CONFIG_DIR.mkdirs();
            Files.writeString(CONFIG_FILE.toPath(), GSON.toJson(DATA), StandardCharsets.UTF_8);
         }
      } catch (Exception e) {
         FXChat.LOGGER.error("[FXChat] Não foi possível ler ou gravar o fxteam.json; usando os valores atuais", e);
      }
   }

   /** Na primeira execução, reaproveita os valores que o FXCore guardava no core.json. */
   private static void importFromCore() throws Exception {
      File core = new File(CONFIG_DIR, "core.json");
      if (!core.exists()) {
         return;
      }

      JsonObject json = JsonParser.parseString(Files.readString(core.toPath(), StandardCharsets.UTF_8)).getAsJsonObject();
      if (json.has("teamMaxMembers")) {
         DATA.teamMaxMembers = json.get("teamMaxMembers").getAsInt();
      }

      if (json.has("teamInviteExpireSeconds")) {
         DATA.teamInviteExpireSeconds = json.get("teamInviteExpireSeconds").getAsInt();
      }
   }
}
