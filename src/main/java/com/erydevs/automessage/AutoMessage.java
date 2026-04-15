package com.erydevs.automessage;

import com.erydevs.config.Configs;
import com.erydevs.utils.HexUtils;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitTask;

import java.util.List;
import java.util.Random;

@RequiredArgsConstructor
public class AutoMessage {
    private final JavaPlugin plugin;
    private final Configs configs;
    private final Random random = new Random();
    
    @Getter
    private BukkitTask task;

    public void start() {
        if (!configs.isAutoMessageEnabled()) {
            return;
        }

        int messageCount = configs.getAutoMessageCount();
        if (messageCount == 0) {
            return;
        }

        long interval = configs.getAutoMessageInterval();
        task = Bukkit.getScheduler().runTaskTimer(plugin, () -> {
            int randomId = random.nextInt(messageCount) + 1;
            List<String> messageLines = configs.getAutoMessage(randomId);
            
            for (String line : messageLines) {
                String colored = HexUtils.colorize(line);
                Bukkit.getOnlinePlayers().forEach(p -> p.sendMessage(colored));
            }
        }, interval, interval);
    }

    public void stop() {
        if (task != null) {
            task.cancel();
            task = null;
        }
    }
}
