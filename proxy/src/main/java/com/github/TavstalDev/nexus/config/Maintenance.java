package com.github.TavstalDev.nexus.config;

import com.github.TavstalDev.nexus.config.maintenance.MaintenancePlayer;
import com.velocitypowered.api.proxy.Player;
import lombok.Getter;
import lombok.Setter;
import org.spongepowered.configurate.objectmapping.ConfigSerializable;

import java.util.LinkedHashSet;

@Getter
@ConfigSerializable
@SuppressWarnings("FieldMayBeFinal")
public class Maintenance {
    @Setter
    private boolean enabled;
    private LinkedHashSet<MaintenancePlayer> players;

    public Maintenance() {
        this.enabled = false;
        this.players = new LinkedHashSet<>();
    }

    public void addPlayer(String player, Player adder) {
        players.add(new MaintenancePlayer(player, adder.getUsername(), System.currentTimeMillis()));
    }

    public void addPlayer(String player) {
        players.add(new MaintenancePlayer(player, "console", System.currentTimeMillis()));
    }

    public void removePlayer(String player) {
        players.removeIf(p -> p.getName().equals(player));
    }

    public boolean isPlayerAllowed(Player player) {
        return players.stream().anyMatch(p -> p.getName().equals(player.getUsername()));
    }

    public boolean isPlayerAllowed(String playerName) {
        return players.stream().anyMatch(p -> p.getName().equals(playerName));
    }
}
