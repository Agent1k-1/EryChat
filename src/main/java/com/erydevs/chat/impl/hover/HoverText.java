package com.erydevs.chat.impl.hover;

import com.erydevs.config.Configs;
import com.erydevs.papi.PlaceholderAPIHook;
import com.erydevs.utils.HexUtils;
import lombok.RequiredArgsConstructor;
import net.md_5.bungee.api.chat.HoverEvent;
import net.md_5.bungee.api.chat.TextComponent;
import net.md_5.bungee.api.chat.HoverEvent.Action;
import net.md_5.bungee.api.chat.hover.content.Text;
import org.bukkit.entity.Player;

import java.util.List;

@RequiredArgsConstructor
public class HoverText {
    private final Configs configs;
    private final PlaceholderAPIHook placeholderAPI;

    public boolean isHoverEnabled() {
        return configs.isHoverEnabled();
    }

    public TextComponent createHoverComponent(Player player, String displayName) {
        TextComponent component = new TextComponent(displayName);

        if (!isHoverEnabled()) {
            return component;
        }

        List<String> hoverText = configs.getHoverText();
        if (hoverText.isEmpty()) {
            return component;
        }

        StringBuilder hoverContent = new StringBuilder();
        for (String line : hoverText) {
            String processed = placeholderAPI.setPlaceholders(player, line);
            String colored = HexUtils.colorize(processed);
            hoverContent.append(colored).append("\n");
        }

        String finalHover = hoverContent.toString().trim();
        component.setHoverEvent(new HoverEvent(Action.SHOW_TEXT, new Text(finalHover)));

        return component;
    }
}
