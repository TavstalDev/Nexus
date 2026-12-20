package com.github.TavstalDev.nexus.util;

import com.github.TavstalDev.nexus.services.config.IConfigService;
import com.velocitypowered.api.command.CommandSource;
import com.github.TavstalDev.nexus.Nexus;
import lombok.SneakyThrows;
import net.kyori.adventure.text.Component;
import org.intellij.lang.annotations.RegExp;
import org.jetbrains.annotations.NotNull;

import java.util.Map;

/**
 * The MessageUtil class provides utility methods for sending rich messages to players or command sources.
 * It supports parameterized messages and color code translations.
 */
/**
 * Message formatting and sending helpers.
 */
public class MessageUtils {

    /**
     * Replaces {@code %key%} placeholders in a message.
     */
    public static String buildMessage(@NotNull String message, @NotNull Map<String, Object> parameters) {
        String rawMessage = message;

        // Get the keys
        var keys = parameters.keySet();
        for (@RegExp var dirKey : keys) {
            @RegExp String finalKey;
            if (dirKey.startsWith("%"))
                finalKey = dirKey;
            else
                finalKey = "%" + dirKey + "%";
            rawMessage = rawMessage.replace(finalKey, parameters.get(dirKey).toString());
        }

        return rawMessage;
    }

    /**
     * Builds a formatted Adventure component from a message and placeholders.
     */
    public static Component buildMessageComp(@NotNull String message, @NotNull Map<String, Object> parameters) {
        return AdventureUtils.parse(buildMessage(message, parameters), true);
    }

    @SneakyThrows
    /**
     * Sends a formatted message to a command source.
     */
    public static void sendRichMsg(CommandSource player, String message) {
        message = message.replace("%prefix%", Nexus.instance.getRequiredService(IConfigService.class).getSettings().getPrefix());
        player.sendMessage(AdventureUtils.parse(message, true));
    }

    /**
     * Sends a formatted message with placeholders to a command source.
     */
    public static void sendRichMsg(CommandSource player, String message, Map<String, Object> parameters) {
        sendRichMsg(player, buildMessage(message, parameters));
    }
}