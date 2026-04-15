package com.erydevs.papi;

import lombok.RequiredArgsConstructor;
import me.clip.placeholderapi.PlaceholderAPI;
import org.bukkit.entity.Player;

@RequiredArgsConstructor
public class PlaceholderAPIHook {
    private final Object plugin;

    public String setPlaceholders(Player player, String text) {
        if (text == null || player == null) {
            return text;
        }
        return PlaceholderAPI.setPlaceholders(player, text);
    }
}