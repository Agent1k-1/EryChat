package com.erydevs.config;

import lombok.Getter;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Getter
public class Configs {

    private final JavaPlugin plugin;
    private FileConfiguration config;

    public Configs(JavaPlugin plugin) {
        this.plugin = plugin;
    }

    public void loadConfigs() {
        plugin.saveDefaultConfig();
        config = plugin.getConfig();
    }

    public void reloadConfig() {
        plugin.reloadConfig();
        config = plugin.getConfig();
    }

    public String getGlobalChatFormat() {
        return config.getString("chat.chat-formats.global.format");
    }

    public String getGlobalChatSymbol() {
        return config.getString("chat.chat-formats.global.symbol");
    }

    public String getGlobalChatPermission() {
        return config.getString("chat.chat-formats.global.permission");
    }
    public boolean isSpyEnabled() {
        return config.getBoolean("chat.chat-formats.spy.enabled");
    }

    public String getSpyChatFormat() {
        return config.getString("chat.chat-formats.spy.format");
    }

    public String getLocalChatFormat() {
        return config.getString("chat.chat-formats.local.format");
    }

    public String getLocalChatSymbol() {
        return config.getString("chat.chat-formats.local.symbol");
    }

    public int getLocalChatDistance() {
        return config.getInt("chat.chat-formats.local.distance");
    }

    public String getLocalChatPermission() {
        return config.getString("chat.chat-formats.local.permission");
    }

    public Map<String, String> getAllChatFormats() {
        Map<String, String> formats = new HashMap<>();
        formats.put("global", getGlobalChatFormat());
        formats.put("local", getLocalChatFormat());
        return formats;
    }

    public String getNoPermissionMessage() {
        return config.getString("chat.messages.no-permission");
    }

    public boolean isAntispamEnabled() {
        return config.getBoolean("chat.filter-settings.antispam.enabled");
    }

    public int getAntispamMaxSpam() {
        return config.getInt("chat.filter-settings.antispam.max-spam");
    }

    public double getAntispamCooldown() {
        return config.getDouble("chat.filter-settings.antispam.cooldown");
    }

    public String getAntispamMessage() {
        return config.getString("chat.messages.antispam");
    }

    public boolean isAnticapsEnabled() {
        return config.getBoolean("chat.filter-settings.anticaps.enabled");
    }

    public int getAnticapsThreshold() {
        return config.getInt("chat.filter-settings.anticaps.caps");
    }

    public String getAnticapsType() {
        return config.getString("chat.filter-settings.anticaps.type");
    }

    public String getAnticapsMessage() {
        return config.getString("chat.messages.anticaps");
    }

    public boolean isJoinMessageEnabled() {
        return config.getBoolean("chat.server-settings.join.enabled");
    }

    public String getJoinMessage() {
        return config.getString("chat.server-settings.join.message");
    }

    public String getJoinSound() {
        return config.getString("chat.server-settings.join.sound");
    }

    public boolean isLeaveMessageEnabled() {
        return config.getBoolean("chat.server-settings.leave.enabled");
    }

    public String getLeaveMessage() {
        return config.getString("chat.server-settings.leave.message");
    }

    public String getLeaveSound() {
        return config.getString("chat.server-settings.leave.sound");
    }

    public boolean isDeathMessageEnabled() {
        return config.getBoolean("chat.server-settings.death.enabled");
    }

    public String getDeathMessage() {
        return config.getString("chat.server-settings.death.message");
    }

    public String getDeathSound() {
        return config.getString("chat.server-settings.death.sound");
    }

    public boolean isWelcomeSettingsEnabled() {
        return config.getBoolean("chat.welcome-settings.enabled");
    }

    public List<String> getWelcomeText() {
        return config.getStringList("chat.welcome-settings.text");
    }

    public boolean isMentionsEnabled() {
        return config.getBoolean("chat.mentions.enabled");
    }

    public String getMentionNotifyMessage() {
        return config.getString("chat.mentions.notify-message");
    }

    public String getMentionNotifySound() {
        return config.getString("chat.mentions.sound");
    }

    public String getMentionSymbol() {
        return config.getString("chat.mentions.type-simbol");
    }

    public boolean isAutoMessageEnabled() {
        return config.getBoolean("chat.auto-message.enabled");
    }

    public long getAutoMessageInterval() {
        return config.getLong("chat.auto-message.interval") * 20L;
    }

    public List<String> getAutoMessage(int messageId) {
        return config.getStringList("chat.auto-message.messages." + messageId);
    }

    public int getAutoMessageCount() {
        if (!config.contains("chat.auto-message.messages")) {
            return 0;
        }
        return config.getConfigurationSection("chat.auto-message.messages").getKeys(false).size();
    }

    public boolean isHoverEnabled() {
        return config.getBoolean("chat.hover-setting.hover");
    }

    public List<String> getHoverText() {
        return config.getStringList("chat.hover-setting.text");
    }

    public boolean isChatFilterEnabled() {
        return config.getBoolean("chat.filter-settings.chatfilter.enabled");
    }
}


