package com.github.TavstalDev.nexus.services.customChat;

import com.github.TavstalDev.nexus.config.main.CustomChatConfig;
import com.github.TavstalDev.nexus.services.config.IConfigService;
import com.github.TavstalDev.nexus.util.MessageUtils;
import com.velocitypowered.api.proxy.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/** {@inheritDoc} */
public class CustomChatService implements ICustomChatService {
    private final IConfigService configService;
    private final HashMap<UUID, String> toggledChats = new HashMap<>();

    public CustomChatService(IConfigService configService) {
        this.configService = configService;
    }

    /** {@inheritDoc} */
    @Override
    public void toggleChat(@NotNull Player player, @NotNull String chatName) {
        final UUID playerUUID = player.getUniqueId();
        final boolean hasToggled = toggledChats.containsKey(playerUUID);
        final var messages = configService.getMessages();

        if (hasToggled && toggledChats.get(playerUUID).equals(chatName)) {
            // Turn off the toggled chat if the player is already in the specified chat.
            toggledChats.remove(playerUUID);
            MessageUtils.sendRichMsg(player, messages.getCustomChat().getToggleOff(), Map.of("chat", chatName));
            return;
        }

        // Switch to the new chat or toggle it on if no chat is currently toggled.
        toggledChats.put(playerUUID, chatName);
        if (hasToggled)
            MessageUtils.sendRichMsg(player, messages.getCustomChat().getSwitchedTo(), Map.of("chat", chatName));
        else
            MessageUtils.sendRichMsg(player, messages.getCustomChat().getToggleOn(), Map.of("chat", chatName));
    }

    /** {@inheritDoc} */
    @Override
    public @Nullable CustomChatConfig getToggledChat(@NotNull UUID playerId) {
        if (!toggledChats.containsKey(playerId))
            return null;

        String chatName = toggledChats.get(playerId);
        if (chatName == null || chatName.isEmpty())
            return null;

        final var settings = configService.getSettings();
        return settings.getCustomChatByName(chatName);
    }
}
