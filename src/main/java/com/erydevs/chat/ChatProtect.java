package com.erydevs.chat;

import com.erydevs.config.Configs;
import lombok.RequiredArgsConstructor;
import org.bukkit.entity.Player;

@RequiredArgsConstructor
public class ChatProtect {
    private final Configs configs;

    public String formatMessage(Player player, String message, ChatType chatType) {
        String format = chatType == ChatType.GLOBAL 
            ? configs.getGlobalChatFormat() 
            : configs.getLocalChatFormat();
        
        if (format == null) {
            return message;
        }

        return format
            .replace("%name%", player.getName())
            .replace("%message%", message);
    }

    public int getDistanceForChat(ChatType chatType) {
        return chatType == ChatType.LOCAL ? configs.getLocalChatDistance() : 0;
    }

    public boolean requiresPermission(ChatType chatType) {
        String permission = chatType == ChatType.GLOBAL 
            ? configs.getGlobalChatPermission() 
            : configs.getLocalChatPermission();
        return permission != null && !permission.equalsIgnoreCase("NONE");
    }

    public String getPermission(ChatType chatType) {
        return chatType == ChatType.GLOBAL 
            ? configs.getGlobalChatPermission() 
            : configs.getLocalChatPermission();
    }

    public String getSpyChatFormat() {
        return configs.getSpyChatFormat();
    }

    public String formatSpyMessage(Player player, String message) {
        String format = getSpyChatFormat();
        if (format == null) {
            return message;
        }

        return format
            .replace("%name%", player.getName())
            .replace("%message%", message);
    }
}


