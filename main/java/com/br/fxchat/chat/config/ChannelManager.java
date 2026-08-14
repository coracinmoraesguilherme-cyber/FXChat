package com.br.fxchat.chat.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.neoforged.fml.loading.FMLPaths;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.HashMap;
import java.util.Map;

public class ChannelManager {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final File CHANNELS_DIR = FMLPaths.CONFIGDIR.get().resolve("fxchat/channels").toFile();
    public static final Map<String, ChatChannel> CHANNELS = new HashMap<>();

    public static void loadChannels() {
        CHANNELS.clear();

        if(!CHANNELS_DIR.exists()) {
            CHANNELS_DIR.mkdir();
            criarCanaisPadrao();
        }

        File[] files = CHANNELS_DIR.listFiles((dir, name) -> name.endsWith(".json"));
        if (files != null) {
            for (File file : files) {
                try (FileReader reader = new FileReader(file)) {
                    ChatChannel channel = GSON.fromJson(reader, ChatChannel.class);
                    if (channel != null && channel.getCommand() != null) {
                        CHANNELS.put(channel.getCommand().toLowerCase(), channel);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }
    private static void criarCanaisPadrao() {
    salvarCanal(new ChatChannel("Local", "l", "§e[L] {prefix}§f{player}§8: §e{msg}", 100.0, 0));
    salvarCanal(new ChatChannel("Global", "g", "§c[G] {prefix}§f{player}§8: §f{msg}", -1.0, 0));
    salvarCanal(new ChatChannel("Staff", "s", "§b[STAFF] {prefix}§f{player}§8: §d{msg}", -1.0, 2));
    }

    private static void salvarCanal(ChatChannel channel) {
        File file = new File(CHANNELS_DIR, channel.getCommand() + ".json");
        try (FileWriter write = new FileWriter(file)) {
            GSON.toJson(channel, write);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
