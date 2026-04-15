package com.erydevs.filter;

import com.erydevs.chat.impl.Cooldowns;
import com.erydevs.config.Configs;
import lombok.RequiredArgsConstructor;
import org.bukkit.entity.Player;

import java.util.concurrent.TimeUnit;

@RequiredArgsConstructor
public class AntiSpam {
    private final Configs configs;

    public boolean hasCooldown(Player player) {
        if (!configs.isAntispamEnabled()) {
            return false;
        }

        if (!Cooldowns.hasCooldown(player.getUniqueId())) {
            long cooldownTime = (long) configs.getAntispamCooldown() * 1000L;
            Cooldowns.setChatCooldown(player.getUniqueId(), System.currentTimeMillis() + cooldownTime);
            return false;
        }

        return true;
    }

    public long getRemainingSeconds(Player player) {
        long startTimeMillis = System.currentTimeMillis();
        long endTimeMillis = Cooldowns.getMillisOfEndCooldown(player.getUniqueId());
        long differenceMillis = endTimeMillis - startTimeMillis;
        return TimeUnit.MILLISECONDS.toSeconds(differenceMillis) % 60;
    }
}