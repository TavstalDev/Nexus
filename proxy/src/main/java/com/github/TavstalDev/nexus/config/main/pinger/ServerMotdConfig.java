package com.github.TavstalDev.nexus.config.main.pinger;

import lombok.Getter;
import org.spongepowered.configurate.objectmapping.ConfigSerializable;

@Getter
@ConfigSerializable
public class ServerMotdConfig {
    private final String line1;
    private final String line2;

    public ServerMotdConfig() {
        this.line1 = "&b&lExample &8[&31.21.х&8]";
        this.line2 = "&8> &7Welcome to the &bExample&7 network!";
    }

    public ServerMotdConfig(String line1, String line2) {
        this.line1 = line1;
        this.line2 = line2;
    }
}
