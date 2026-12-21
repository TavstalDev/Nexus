package com.github.TavstalDev.nexus.events;

import com.github.TavstalDev.nexus.Nexus;
import com.github.TavstalDev.nexus.services.customChat.ICustomChatService;
import com.github.TavstalDev.nexus.util.MessageUtils;
import com.velocitypowered.api.event.AwaitingEventExecutor;
import com.velocitypowered.api.event.EventTask;
import com.velocitypowered.api.event.player.PlayerChatEvent;
import com.velocitypowered.api.proxy.Player;
import net.kyori.adventure.text.Component;
import org.checkerframework.checker.nullness.qual.Nullable;

import java.util.Map;

/**
 * Routes messages to toggled custom chat channels.
 */
public class ChatEventListener implements AwaitingEventExecutor<PlayerChatEvent> {
    private final ICustomChatService chatService;

    /**
     * Registers the chat listener.
     */
    public ChatEventListener(Nexus plugin, ICustomChatService chatService) {
        this.chatService = chatService;
        plugin.getProxy().getEventManager().register(plugin, PlayerChatEvent.class, this);
    }

    @Override
    public @Nullable EventTask executeAsync(PlayerChatEvent event) {
        return EventTask.async(() -> {
            Player player = event.getPlayer();

            // Retrieve the toggled custom chat channel for the player.
            var toggledChat = chatService.getToggledChat(player.getUniqueId());
            if (toggledChat == null || !toggledChat.isEnabled())
                return;

            // Cancel the default chat event.
            event.setResult(PlayerChatEvent.ChatResult.denied());

            // Build the custom chat message using the specified format.
            Component message = MessageUtils.buildMessageComp(toggledChat.getFormat(), Map.of(
                    "player", player.getUsername(),
                    "message", event.getMessage()
            ));

            // Retrieve the permission required to view the custom chat messages.
            var permission = toggledChat.getPermission();

            // Send the custom chat message to all players with the required permission.
            Nexus.instance.getProxy().getAllPlayers().stream()
                    .filter(x -> x.hasPermission(permission))
                    .forEach(x -> x.sendMessage(message));
        });
    }
}