package com.github.TavstalDev.nexus.services.customChat;

import com.github.TavstalDev.nexus.config.Messages;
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
    private final Messages messages;
    private final HashMap<UUID, String> toggledChats = new HashMap<>();

    public CustomChatService(IConfigService configService) {
        this.messages = configService.getMessages();
    }

    /** {@inheritDoc} */
    @Override
    public void toggleChat(@NotNull Player player, @NotNull String chatName) {
        final UUID playerUUID = player.getUniqueId();
        final boolean hasToggled = toggledChats.containsKey(playerUUID);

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
    public @Nullable CustomChatConfig getToggledChat(@NotNull UUID playerUUID) {
        return null;
    }
}
