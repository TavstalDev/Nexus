package com.github.TavstalDev.nexus.events;

import com.github.TavstalDev.nexus.services.config.IConfigService;
import com.github.TavstalDev.nexus.services.staff.IStaffService;
import com.github.TavstalDev.nexus.util.MessageUtils;
import com.velocitypowered.api.event.AwaitingEventExecutor;
import com.velocitypowered.api.event.EventTask;
import com.velocitypowered.api.event.player.ServerConnectedEvent;
import com.velocitypowered.api.proxy.Player;
import com.github.TavstalDev.nexus.Nexus;
import com.github.TavstalDev.nexus.NexusConstants;
import net.kyori.adventure.text.Component;
import org.jetbrains.annotations.Nullable;

import java.util.Map;

/**
 * Handles staff server-switch notifications.
 */
public class ConnectEventListener implements AwaitingEventExecutor<ServerConnectedEvent> {
    private final IConfigService configService;
    private final IStaffService staffService;

    /**
     * Registers the connect listener.
     */
    public ConnectEventListener(Nexus plugin, IConfigService configService, IStaffService staffService) {
        this.configService = configService;
        this.staffService = staffService;
        plugin.getProxy().getEventManager().register(plugin, ServerConnectedEvent.class, this);
    }

    public @Nullable EventTask executeAsync(ServerConnectedEvent event) {
        return EventTask.async(() -> {
            // Check if the player is switching from another server.
            if (event.getPreviousServer().isEmpty()) {
                return;
            }
            Player player = event.getPlayer();

            // Only proceed if the player has the NexusConstants.STAFF_PERMISSION permission.
            if (!player.hasPermission(NexusConstants.STAFF_PERMISSION)) {
                return;
            }

            // Add the staff member to the staff manager.
            staffService.add(player.getUniqueId());
            var rawMessage = configService.getMessages().getStaff().getSwitchServer();

            // Build the staff switch notification message.
            Component message = MessageUtils.buildMessageComp(rawMessage, Map.of(
                    "player", player.getUsername(),
                    "from", event.getPreviousServer().get().getServerInfo().getName(),
                    "to", event.getServer().getServerInfo().getName()
            ));

            // Notify all other staff members about the server switch.
            Nexus.instance.getProxy().getAllPlayers()
                    .stream()
                    .filter(x -> x != player && x.hasPermission(NexusConstants.STAFF_PERMISSION))
                    .forEach(x -> x.sendMessage(message));
        });
    }
}