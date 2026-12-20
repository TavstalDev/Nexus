package com.github.TavstalDev.nexus.config.maintenance;

import lombok.Getter;
import org.spongepowered.configurate.objectmapping.ConfigSerializable;

import java.time.LocalDateTime;

@Getter
@SuppressWarnings("FieldMayBeFinal")
@ConfigSerializable
public class MaintenancePlayer {
    private String name;
    private String addedBy;
    private long addedAt;

    public MaintenancePlayer() {
        this.name = "Unknown";
        this.addedBy = "Unknown";
        this.addedAt = System.currentTimeMillis();
    }

    public MaintenancePlayer(String name, String addedBy, long addedAt) {
        this.name = name;
        this.addedBy = addedBy;
        this.addedAt = addedAt;
    }

    public LocalDateTime getAddedAtDateTime() {
        return LocalDateTime.ofEpochSecond(addedAt / 1000, 0, java.time.ZoneOffset.UTC);
    }
}
