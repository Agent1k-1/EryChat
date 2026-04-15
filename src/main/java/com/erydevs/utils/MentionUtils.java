package com.erydevs.utils;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class MentionUtils {

    public static Set<Player> findMentions(String message, String symbol, Player sender) {
        Set<Player> mentioned = new HashSet<>();
        String escapedSymbol = Pattern.quote(symbol);
        Pattern pattern = Pattern.compile(escapedSymbol + "([a-zA-Z0-9_]{1,16})");
        Matcher matcher = pattern.matcher(message);

        while (matcher.find()) {
            String playerName = matcher.group(1);
            Player player = Bukkit.getPlayer(playerName);
            if (player != null && player.isOnline() && !player.equals(sender)) {
                mentioned.add(player);
            }
        }

        return mentioned;
    }

    public static String highlightMentions(String message, String symbol) {
        String escapedSymbol = Pattern.quote(symbol);
        return message.replaceAll(escapedSymbol + "([a-zA-Z0-9_]{1,16})", "&e&l" + symbol + "$1&r");
    }

    public static boolean hasMentions(String message, String symbol) {
        String escapedSymbol = Pattern.quote(symbol);
        Pattern pattern = Pattern.compile(escapedSymbol + "([a-zA-Z0-9_]{1,16})");
        return pattern.matcher(message).find();
    }
}
