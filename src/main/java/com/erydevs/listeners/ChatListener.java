package com.erydevs.listeners;

import com.erydevs.chat.ChatProtect;
import com.erydevs.chat.ChatType;
import com.erydevs.chat.impl.hover.HoverText;
import com.erydevs.config.Configs;
import com.erydevs.filter.AntiSpam;
import com.erydevs.filter.ChatFilter;
import com.erydevs.anticaps.AntiCaps;
import com.erydevs.papi.PlaceholderAPIHook;
import com.erydevs.utils.HexUtils;
import com.erydevs.utils.MentionUtils;
import lombok.RequiredArgsConstructor;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.api.chat.TextComponent;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.HashSet;
import java.util.Set;

@RequiredArgsConstructor
public class ChatListener implements Listener {

    private final ChatProtect chatProtect;
    private final PlaceholderAPIHook placeholderAPI;
    private final Configs configs;
    private final JavaPlugin plugin;
    private final AntiSpam antiSpam;
    private final AntiCaps antiCaps;
    private final ChatFilter chatFilter;
    private final HoverText hoverText;

    @EventHandler
    public void onPlayerChat(AsyncPlayerChatEvent event) {
        Player player = event.getPlayer();
        String message = event.getMessage().trim();

        if (message.isEmpty()) {
            return;
        }

        if (antiSpam.hasCooldown(player)) {
            event.setCancelled(true);
            long seconds = antiSpam.getRemainingSeconds(player);
            String antispamMsg = configs.getAntispamMessage().replace("%seconds%", String.valueOf(seconds));
            player.sendMessage(HexUtils.colorize(antispamMsg));
            return;
        }

        ChatType chatType = message.startsWith("!") ? ChatType.GLOBAL : ChatType.LOCAL;
        String cleanMessage = chatType == ChatType.GLOBAL ? message.substring(1).trim() : message;

        if (antiCaps.isBlockedByCaps(cleanMessage)) {
            player.sendMessage(HexUtils.colorize(configs.getAnticapsMessage()));
            String fixed = antiCaps.fixCaps(cleanMessage);
            if (fixed == null) {
                event.setCancelled(true);
                return;
            }
            cleanMessage = fixed;
        }

        cleanMessage = chatFilter.filterMessage(cleanMessage);

        if (chatProtect.requiresPermission(chatType) && !player.hasPermission(chatProtect.getPermission(chatType))) {
            event.setCancelled(true);
            player.sendMessage(HexUtils.colorize(configs.getNoPermissionMessage()));
            return;
        }

        String formatted = chatProtect.formatMessage(player, cleanMessage, chatType);
        String highlighted = MentionUtils.highlightMentions(formatted, configs.getMentionSymbol());
        String colored = HexUtils.colorize(placeholderAPI.setPlaceholders(player, highlighted));

        event.setCancelled(true);
        
        String consolePlain = HexUtils.stripColors(colored);
        plugin.getLogger().info(consolePlain);
        
        BaseComponent[] messageComponents = buildMessageComponents(player, colored);
        
        if (configs.isMentionsEnabled() && MentionUtils.hasMentions(cleanMessage, configs.getMentionSymbol())) {
            Set<Player> mentioned = MentionUtils.findMentions(cleanMessage, configs.getMentionSymbol(), player);
            String notifyMessage = configs.getMentionNotifyMessage();
            notifyMessage = HexUtils.colorize(placeholderAPI.setPlaceholders(player, notifyMessage));
            
            try {
                Sound sound = Sound.valueOf(configs.getMentionNotifySound());
                for (Player mentionedPlayer : mentioned) {
                    mentionedPlayer.sendMessage(notifyMessage);
                    mentionedPlayer.playSound(mentionedPlayer.getLocation(), sound, 1.0f, 1.0f);
                }
            } catch (IllegalArgumentException e) {
                for (Player mentionedPlayer : mentioned) {
                    mentionedPlayer.sendMessage(notifyMessage);
                }
            }
        }
        
        if (chatType == ChatType.LOCAL) {
            Set<Player> nearby = new HashSet<>();
            int distance = chatProtect.getDistanceForChat(chatType);
            player.getWorld().getPlayers().forEach(p -> {
                if (p.getLocation().distance(player.getLocation()) <= distance) {
                    nearby.add(p);
                }
            });
            nearby.forEach(p -> p.spigot().sendMessage(messageComponents));

            if (configs.isSpyEnabled()) {
                String spyFormatted = chatProtect.formatSpyMessage(player, cleanMessage);
                String spyColored = HexUtils.colorize(placeholderAPI.setPlaceholders(player, spyFormatted));
                player.getServer().getOnlinePlayers().forEach(p -> {
                    if (p.hasPermission("chat.spy") && !nearby.contains(p)) {
                        p.sendMessage(spyColored);
                    }
                });
            }
        } else {
            for (Player p : player.getServer().getOnlinePlayers()) {
                p.spigot().sendMessage(messageComponents);
            }
        }
    }

    private BaseComponent[] buildMessageComponents(Player player, String colored) {
        String[] parts = colored.split(player.getName(), 2);
        
        if (parts.length == 1) {
            return TextComponent.fromLegacyText(colored);
        }

        TextComponent beforeName = new TextComponent(TextComponent.fromLegacyText(parts[0]));
        TextComponent playerName = hoverText.createHoverComponent(player, player.getName());
        TextComponent afterName = new TextComponent(TextComponent.fromLegacyText(parts.length > 1 ? parts[1] : ""));

        beforeName.addExtra(playerName);
        beforeName.addExtra(afterName);
        
        return new BaseComponent[] { beforeName };
    }
}