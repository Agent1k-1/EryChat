package com.erydevs.listeners;

import com.erydevs.config.Configs;
import com.erydevs.papi.PlaceholderAPIHook;
import com.erydevs.utils.HexUtils;
import lombok.RequiredArgsConstructor;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.HashMap;
import java.util.Map;

@RequiredArgsConstructor
public class ServerListener implements Listener {

    private final Configs configs;
    private final PlaceholderAPIHook placeholderAPI;
    private final JavaPlugin plugin;
    private final Map<String, Long> playerJoinTimes = new HashMap<>();

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        Player player = event.getPlayer();
        
        if (configs.isJoinMessageEnabled()) {
            String joinMessage = configs.getJoinMessage();
            String withPlaceholders = placeholderAPI.setPlaceholders(player, joinMessage);
            String colored = HexUtils.colorize(withPlaceholders);
            event.setJoinMessage(colored);
            playSound(player, configs.getJoinSound());
        } else {
            event.setJoinMessage(null);
        }

        if (configs.isWelcomeSettingsEnabled()) {
            for (String line : configs.getWelcomeText()) {
                String withPlaceholders = placeholderAPI.setPlaceholders(player, line);
                String colored = HexUtils.colorize(withPlaceholders);
                player.sendMessage(colored);
            }
        }
    }

    @EventHandler
    public void onPlayerQuit(PlayerQuitEvent event) {
        Player player = event.getPlayer();
        
        if (configs.isLeaveMessageEnabled()) {
            String leaveMessage = configs.getLeaveMessage();
            String withPlaceholders = placeholderAPI.setPlaceholders(player, leaveMessage);
            String colored = HexUtils.colorize(withPlaceholders);
            event.setQuitMessage(colored);
            playSound(player, configs.getLeaveSound());
        } else {
            event.setQuitMessage(null);
        }

        playerJoinTimes.remove(player.getName());
    }

    @EventHandler
    public void onPlayerDeath(PlayerDeathEvent event) {
        Player player = event.getEntity();
        
        if (configs.isDeathMessageEnabled()) {
            String deathMessage = configs.getDeathMessage();
            String withPlaceholders = placeholderAPI.setPlaceholders(player, deathMessage);
            String colored = HexUtils.colorize(withPlaceholders);
            player.getServer().broadcastMessage(colored);
            playSound(player, configs.getDeathSound());
        }
    }

    private void playSound(Player player, String soundName) {
        if (soundName == null || soundName.isEmpty()) {
            return;
        }

        try {
            Sound sound = Sound.valueOf(soundName);
            player.getWorld().playSound(player.getLocation(), sound, 1.0f, 1.0f);
        } catch (IllegalArgumentException ignored) {
        }
    }
}
