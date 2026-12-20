package com.github.TavstalDev.nexus.services.customChat;

import com.github.TavstalDev.nexus.config.main.CustomChatConfig;
import com.velocitypowered.api.proxy.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

/**
 * Manages custom chat channel toggles for players.
 */
public interface ICustomChatService {

    /**
     * Toggles a custom chat channel for the given player.
     *
     * @param player   target player
     * @param chatName chat channel name
     */
    void toggleChat(@NotNull Player player, @NotNull String chatName);

    /**
     * Gets the currently toggled custom chat for a player.
     *
     * @param playerUUID player UUID
     * @return toggled chat config, or {@code null} if none
     */
    @Nullable CustomChatConfig getToggledChat(@NotNull UUID playerUUID);
}
