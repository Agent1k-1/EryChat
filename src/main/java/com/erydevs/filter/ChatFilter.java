package com.erydevs.filter;

import com.erydevs.config.Configs;
import lombok.RequiredArgsConstructor;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.File;
import java.util.List;

@RequiredArgsConstructor
public class ChatFilter {
    private final JavaPlugin plugin;
    private final Configs configs;
    private FileConfiguration chatFilterConfig;
    private List<String> blockedWords;

    public void loadChatFilter() {
        File chatFilterFile = new File(plugin.getDataFolder(), "chatfilter.yml");
        if (!chatFilterFile.exists()) {
            plugin.saveResource("chatfilter.yml", false);
        }
        chatFilterConfig = YamlConfiguration.loadConfiguration(chatFilterFile);
        blockedWords = chatFilterConfig.getStringList("chat-filter.filter");
    }

    public void reloadChatFilter() {
        File chatFilterFile = new File(plugin.getDataFolder(), "chatfilter.yml");
        chatFilterConfig = YamlConfiguration.loadConfiguration(chatFilterFile);
        blockedWords = chatFilterConfig.getStringList("chat-filter.filter");
    }

    public boolean containsBannedWords(String message) {
        if (!configs.isChatFilterEnabled()) {
            return false;
        }

        String lowerMessage = message.toLowerCase();
        for (String word : blockedWords) {
            if (lowerMessage.contains(word.toLowerCase())) {
                return true;
            }
        }
        return false;
    }

    public String filterMessage(String message) {
        if (!configs.isChatFilterEnabled()) {
            return message;
        }

        String filtered = message;
        for (String word : blockedWords) {
            filtered = filterWord(filtered, word);
        }
        return filtered;
    }

    private String filterWord(String message, String word) {
        String pattern = "(?i)" + java.util.regex.Pattern.quote(word);
        String replacement = word.substring(0, 1) + "*".repeat(word.length() - 1);
        return message.replaceAll(pattern, replacement);
    }
}
