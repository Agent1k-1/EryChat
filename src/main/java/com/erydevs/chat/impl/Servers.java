package com.erydevs.chat.impl;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public class Servers {
    private final boolean enabled;
    private final String joinMessage;
    private final String joinSound;
    private final String leaveMessage;
    private final String leaveSound;
}
