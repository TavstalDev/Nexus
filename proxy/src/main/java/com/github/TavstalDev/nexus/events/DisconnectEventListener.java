package com.github.TavstalDev.nexus.events;

import com.github.TavstalDev.nexus.Nexus;
import com.github.TavstalDev.nexus.NexusConstants;
import com.github.TavstalDev.nexus.config.Messages;
import com.github.TavstalDev.nexus.services.config.IConfigService;
import com.github.TavstalDev.nexus.services.staff.IStaffService;
import com.github.TavstalDev.nexus.util.MessageUtils;
import com.velocitypowered.api.event.Subscribe;
import com.velocitypowered.api.event.connection.DisconnectEvent;
import com.velocitypowered.api.proxy.Player;

import java.util.Map;

/**
 * Handles player disconnect actions such as staff tracking and notifications.
 */
public class DisconnectEventListener {
    private final Nexus plugin;
    private final IConfigService configService;
    private final IStaffService staffService;

    /**
     * Registers the disconnect listener.
     */
    public DisconnectEventListener(Nexus plugin, IConfigService configService, IStaffService staffService) {
        this.plugin = plugin;
        this.configService = configService;
        this.staffService = staffService;
        plugin.getProxy().getEventManager().register(plugin, this);
    }

    @Subscribe
    public void onDisconnect(DisconnectEvent event) {
        // Ignore disconnections that occur before the player joins a server.
        if (event.getLoginStatus() == DisconnectEvent.LoginStatus.PRE_SERVER_JOIN)
            return;

        Player player = event.getPlayer();

        // Remove the player from the staff manager.
        staffService.remove(player.getUniqueId());

        // Only proceed if the player has the NexusConstants.STAFF_PERMISSION permission.
        if (!player.hasPermission(NexusConstants.STAFF_PERMISSION))
            return;

        Messages messages = configService.getMessages();
        // Build the staff leave notification message.
        var quitMessage = MessageUtils.buildMessageComp(messages.getStaff().getLeave(), Map.of(
                "player", player.getUsername()
        ));

        // Notify all other staff members about the disconnection.
        plugin.getProxy().getAllPlayers()
                .stream()
                .filter(x -> x != player && x.hasPermission(NexusConstants.STAFF_PERMISSION))
                .forEach(x -> x.sendMessage(quitMessage));
    }
}