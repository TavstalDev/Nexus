package com.github.TavstalDev.nexus.services.customChat;

import com.github.TavstalDev.nexus.config.main.CustomChatConfig;
import com.velocitypowered.api.proxy.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

public interface ICustomChatService {

    void toggleChat(@NotNull Player player, @NotNull String chatName);

    @Nullable CustomChatConfig getToggledChat(@NotNull UUID playerUUID);
}
