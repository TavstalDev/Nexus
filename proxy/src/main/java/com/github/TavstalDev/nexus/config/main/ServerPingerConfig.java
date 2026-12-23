package com.github.TavstalDev.nexus.config.main;

import com.github.TavstalDev.nexus.config.main.pinger.ServerMotdConfig;
import com.github.TavstalDev.nexus.config.main.pinger.ServerSpooferConfig;
import lombok.Getter;
import org.spongepowered.configurate.objectmapping.ConfigSerializable;
import org.spongepowered.configurate.objectmapping.meta.Comment;

import java.util.List;

@Getter
@SuppressWarnings("FieldMayBeFinal")
@ConfigSerializable
public class ServerPingerConfig {
    @Comment("Should the server pinger be enabled?")
    private boolean enabled;
    @Comment("Should the server pinger use a random MOTD from the list below?")
    private List<ServerMotdConfig> motds;

    @Comment("Spoofer settings for the server pinger.")
    private ServerSpooferConfig spoofer;

    public ServerPingerConfig() {
        this.enabled = false;
        this.motds = List.of(new ServerMotdConfig());
        this.spoofer = new ServerSpooferConfig();
    }

    public ServerPingerConfig(boolean enabled, List<ServerMotdConfig> motds, ServerSpooferConfig spoofer) {
        this.enabled = enabled;
        this.motds = motds;
        this.spoofer = spoofer;
    }

}
