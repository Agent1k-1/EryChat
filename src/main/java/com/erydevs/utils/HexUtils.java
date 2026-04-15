package com.erydevs.utils;

import org.bukkit.ChatColor;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class HexUtils {

    private static final Pattern HEX_PATTERN = Pattern.compile("&#([0-9a-fA-F]{6})");

    public static String colorize(String message) {
        if (message == null || message.isEmpty()) {
            return message;
        }
        
        Matcher matcher = HEX_PATTERN.matcher(message);
        StringBuffer result = new StringBuffer();
        
        while (matcher.find()) {
            String replacement = Matcher.quoteReplacement(convertHex(matcher.group(1)));
            matcher.appendReplacement(result, replacement);
        }
        matcher.appendTail(result);
        
        return ChatColor.translateAlternateColorCodes('&', result.toString());
    }

    private static String convertHex(String hex) {
        StringBuilder builder = new StringBuilder("§x");
        for (char c : hex.toCharArray()) {
            builder.append('§').append(c);
        }
        return builder.toString();
    }

    public static String stripColors(String message) {
        if (message == null || message.isEmpty()) {
            return message;
        }
        return message.replaceAll("§.", "")
                      .replaceAll("&#[0-9a-fA-F]{6}", "")
                      .replaceAll("&.", "");
    }
}


