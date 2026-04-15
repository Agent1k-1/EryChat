package com.erydevs.chat.impl;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class Cooldowns {
    private static final Map<UUID, Long> chatCooldowns = new HashMap<>();

    public static void setChatCooldown(UUID uuid, long time) {
        chatCooldowns.put(uuid, time);
    }

    private static void removeChatCooldown(UUID uuid) {
        chatCooldowns.remove(uuid);
    }

    public static boolean hasCooldown(UUID uuid) {
        if (chatCooldowns.containsKey(uuid) && System.currentTimeMillis() >= chatCooldowns.get(uuid)) {
            removeChatCooldown(uuid);
        }
        return chatCooldowns.containsKey(uuid) && System.currentTimeMillis() < chatCooldowns.get(uuid);
    }

    public static long getMillisOfEndCooldown(UUID uuid) {
        return chatCooldowns.get(uuid);
    }
}
