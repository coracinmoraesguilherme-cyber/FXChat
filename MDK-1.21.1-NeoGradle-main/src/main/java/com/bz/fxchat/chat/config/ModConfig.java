package com.bz.fxchat.chat.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.neoforged.fml.loading.FMLPaths;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;

public class ModConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final File CONFIG_FILE = FMLPaths.CONFIGDIR.get().resolve("fxchat/messages.json").toFile();

    public static Messages MESSAGES = new Messages();

    public static class Messages {
        public String canalEntrou = "§aYou joined channel §e[{canal}]§a!";
        public String ninguemOuviu = "§c[!] Nobody heard your message...";
        public String semQuemResponder = "§cYou have no one to reply to!";
        public String destinatarioOffline = "§cThe previous player is no longer online.";
        public String formatoTellRemetente = "§7[§fYou §8-> §f{destinatario}§7] §f{msg}";
        public String formatoTellDestinatario = "§7[§f{remetente} §8-> §fYou§7] §f{msg}";
        public String formatoSpy = "§8[SPY] §7{remetente} §8-> §7{destinatario}: §f{msg}";
        public String spyAtivado = "§a[FXChat] SocialSpy mode enabled!";
        public String spyDesativado = "§c[FXChat] SocialSpy mode disabled.";
        public String reloadSucesso = "§a[FXChat] Settings and messages reloaded successfully!";
        public String canalCriado = "§a[FXChat] Channel '{nome}' (/{comando}) created successfully!";
        public String canalRemovido = "§a[FXChat] Channel for command /{comando} removed!";
        public String canalNaoEncontrado = "§c[FXChat] Channel not found.";
    }

    public static void loadConfig() {
        if (!CONFIG_FILE.getParentFile().exists()) {
            CONFIG_FILE.getParentFile().mkdirs();
        }

        if (CONFIG_FILE.exists()) {
            try (FileReader reader = new FileReader(CONFIG_FILE)) {
                MESSAGES = GSON.fromJson(reader, Messages.class);
                if (MESSAGES == null) {
                    MESSAGES = new Messages();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            saveConfig();
        }
    }

    public static void saveConfig() {
        try (FileWriter writer = new FileWriter(CONFIG_FILE)) {
            GSON.toJson(MESSAGES, writer);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}