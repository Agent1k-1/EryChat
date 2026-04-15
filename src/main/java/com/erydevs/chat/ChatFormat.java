package com.erydevs.chat;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public class ChatFormat {
    private final String format;
    private final String symbol;
    private final int distance;
    private final String permission;

    public ChatFormat(String format, String symbol, int distance) {
        this(format, symbol, distance, "NONE");
    }

    public ChatFormat(String format, String symbol) {
        this(format, symbol, 0, "NONE");
    }

    public boolean isGlobal() {
        return distance == 0;
    }

    public boolean requiresPermission() {
        return !"NONE".equals(permission);
    }
}
