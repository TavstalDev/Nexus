package com.github.TavstalDev.nexus.events;

import com.github.TavstalDev.nexus.services.config.IConfigService;
import com.github.TavstalDev.nexus.services.logger.INexusLogger;
import com.github.TavstalDev.nexus.services.staff.IStaffService;
import com.github.TavstalDev.nexus.util.AdventureUtils;
import com.velocitypowered.api.event.AwaitingEventExecutor;
import com.velocitypowered.api.event.EventTask;
import com.velocitypowered.api.event.proxy.ProxyPingEvent;
import com.velocitypowered.api.proxy.Player;
import com.velocitypowered.api.proxy.server.RegisteredServer;
import com.velocitypowered.api.proxy.server.ServerPing;
import com.github.TavstalDev.nexus.Nexus;
import net.kyori.adventure.text.Component;
import org.jetbrains.annotations.Nullable;

import java.util.HashSet;
import java.util.concurrent.ThreadLocalRandom;

/**
 * Customizes the proxy server list ping response.
 */
public class ProxyPingEventListener implements AwaitingEventExecutor<ProxyPingEvent> {
    private final Nexus plugin;
    private final INexusLogger logger;
    private final IConfigService configService;
    private final IStaffService staffService;

    public ProxyPingEventListener(Nexus plugin, INexusLogger loggerBase,
                                  IConfigService configService, IStaffService staffService) {
        this.plugin = plugin;
        this.logger = loggerBase.withModule(ProxyPingEventListener.class);
        this.configService = configService;
        this.staffService = staffService;
        plugin.getProxy().getEventManager().register(plugin, ProxyPingEvent.class, this);
    }
    
    public @Nullable EventTask executeAsync(ProxyPingEvent event) {
        return EventTask.async(() -> {
            var config = configService.getSettings();
            var serverPinger = config.getServerPinger();
            if (!serverPinger.isEnabled())
                return;

            ServerPing.Builder pong = event.getPing().asBuilder();
            int playerCount = 0;
            var targetServers = serverPinger.getSpoofer().getTargetServers();
            var proxy = Nexus.instance.getProxy();
            if (targetServers.length == 0) {
                playerCount = proxy.getPlayerCount();
            } else {
                HashSet<ServerPing.SamplePlayer> players = new HashSet<>();
                for (String predefinedServer : targetServers) {
                    RegisteredServer server = proxy.getServer(predefinedServer).orElse(null);
                    if (server == null)
                        continue;
                    playerCount += server.getPlayersConnected().size();
                    for (Player connectedPlayer : server.getPlayersConnected()) {
                        players.add(new ServerPing.SamplePlayer(connectedPlayer.getGameProfile().getName(), connectedPlayer.getUniqueId()));
                    }
                }
                pong.clearSamplePlayers();
                pong.samplePlayers(players);
            }
            
            pong.description(this.selectMotd());
            if (serverPinger.getSpoofer().isDisablePlayerHoverList())
                pong.clearSamplePlayers();
            
            if (serverPinger.getSpoofer().isHidePlayerCount()) {
                pong.nullPlayers();
            } else {
                pong.onlinePlayers(playerCount);
            }
            event.setPing(pong.build());
        });
    }
    
    private Component selectMotd() {
        var motds = configService.getSettings().getServerPinger().getMotds();
        if (motds.isEmpty()) {
            logger.warn("No motds found in configuration!");
            return Component.text("No motds found!");
        }
        // If only one motd is found, return it directly
        if (motds.size() == 1) {
            var motd = motds.get(0);
            Component motdComponent = Component.empty();
            motdComponent = motdComponent.append(AdventureUtils.parse(motd.getLine1(), true));
            motdComponent = motdComponent.append(Component.newline());
            motdComponent = motdComponent.append(AdventureUtils.parse(motd.getLine2(), true));
            return motdComponent;
        }

        int randomIndex = ThreadLocalRandom.current().nextInt(motds.size());
        var motd = motds.get(randomIndex);
        Component motdComponent = Component.empty();
        motdComponent = motdComponent.append(AdventureUtils.parse(motd.getLine1(), true));
        motdComponent = motdComponent.append(Component.newline());
        motdComponent = motdComponent.append(AdventureUtils.parse(motd.getLine2(), true));
        return motdComponent;
    }
}