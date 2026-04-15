package com.erydevs.chat;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum ChatType {
    GLOBAL("global", "!"),
    LOCAL("local", "");

    private final String key;
    private final String defaultSymbol;

    public static ChatType fromSymbol(String symbol) {
        if (symbol.isEmpty()) {
            return LOCAL;
        }
        return GLOBAL;
    }
}
