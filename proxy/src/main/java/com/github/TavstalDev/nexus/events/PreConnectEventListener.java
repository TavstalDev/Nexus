package com.github.TavstalDev.nexus.events;

import com.github.TavstalDev.nexus.services.config.IConfigService;
import com.github.TavstalDev.nexus.services.reports.IPlayerReportService;
import com.github.TavstalDev.nexus.services.staff.IStaffService;
import com.github.TavstalDev.nexus.util.AdventureUtils;
import com.velocitypowered.api.event.AwaitingEventExecutor;
import com.velocitypowered.api.event.EventTask;
import com.velocitypowered.api.event.player.ServerPreConnectEvent;
import com.velocitypowered.api.proxy.Player;
import com.github.TavstalDev.nexus.Nexus;
import com.github.TavstalDev.nexus.NexusConstants;
import com.github.TavstalDev.nexus.util.MessageUtils;
import org.jetbrains.annotations.Nullable;

import java.util.Map;

/**
 * Handles pre-connect checks for maintenance, reports, and staff join notifications.
 */
public class PreConnectEventListener implements AwaitingEventExecutor<ServerPreConnectEvent> {
    private final Nexus plugin;
    private final IConfigService configService;
    private final IPlayerReportService playerReportService;
    private final IStaffService staffService;

    public PreConnectEventListener(Nexus plugin, IConfigService configService, IPlayerReportService playerReportService,
                                   IStaffService staffService) {
        this.plugin = plugin;
        this.configService = configService;
        this.playerReportService = playerReportService;
        this.staffService = staffService;
        plugin.getProxy().getEventManager().register(plugin, ServerPreConnectEvent.class, this);
    }

    public @Nullable EventTask executeAsync(ServerPreConnectEvent event) {
        return EventTask.async(() -> {
            Player player = event.getPlayer();
            var maintenance = configService.getMaintenance();
            var messages = configService.getMessages();

            // Check if maintenance mode is enabled and deny access to unauthorized players.
            if (maintenance.isEnabled()) {
                if (!maintenance.isPlayerAllowed(player)) {
                    event.setResult(ServerPreConnectEvent.ServerResult.denied());
                    String serializedFormat = String.join("\n", messages.getMaintenance().getKickMessage());
                    player.disconnect(AdventureUtils.parse(serializedFormat, true));
                    return;
                }
            }

            // Skip further processing if the player is switching servers.
            if (event.getPreviousServer() != null)
                return;

            // Notify staff about player reports if the feature is enabled.
            var reportConfig = configService.getSettings().getPlayerReport();
            if (reportConfig.isEnabled() && reportConfig.isNotifyOnLogin() && player.hasPermission(reportConfig.getNotifyPermission())) {
                var reports = playerReportService.get();
                if (reports.isEmpty()) {
                    MessageUtils.sendRichMsg(player, messages.getCommands().getPlayerReports().getEmpty());
                } else {
                    MessageUtils.sendRichMsg(player, messages.getCommands().getPlayerReports().getCount(),
                            Map.of("count", String.valueOf(reports.size())));
                }
            }

            // Skip further processing if the player is not a staff member.
            if (!player.hasPermission(NexusConstants.STAFF_PERMISSION))
                return;

            // Add the staff member to the staff manager and notify other staff members.
            staffService.add(player.getUniqueId());
            var joinMessage = MessageUtils.buildMessageComp(messages.getStaff().getJoin(), Map.of(
                    "player", player.getUsername()
            ));
            plugin.getProxy().getAllPlayers()
                    .stream()
                    .filter(x -> x != player && x.hasPermission(NexusConstants.STAFF_PERMISSION))
                    .forEach(x -> x.sendMessage(joinMessage));
        });
    }
}