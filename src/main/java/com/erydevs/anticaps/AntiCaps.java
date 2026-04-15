package com.erydevs.anticaps;

import com.erydevs.config.Configs;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class AntiCaps {
    private final Configs configs;

    public double getCapsPercentage(String message) {
        if (message == null || message.isEmpty()) {
            return 0;
        }

        int totalChars = message.length();
        int capsCount = 0;

        for (int i = 0; i < totalChars; i++) {
            char c = message.charAt(i);
            if (Character.isUpperCase(c)) {
                capsCount++;
            }
        }

        return (double) capsCount / totalChars * 100.0;
    }

    public boolean isBlockedByCaps(String message) {
        if (!configs.isAnticapsEnabled()) {
            return false;
        }

        return getCapsPercentage(message) > configs.getAnticapsThreshold();
    }

    public String fixCaps(String message) {
        AntiCapsType type = AntiCapsType.valueOf(configs.getAnticapsType());

        if (type == AntiCapsType.CANCEL) {
            return null;
        } else if (type == AntiCapsType.REPLACE) {
            return message.toLowerCase();
        }
        return message;
    }
}
