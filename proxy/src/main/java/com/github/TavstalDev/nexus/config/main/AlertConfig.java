package com.github.TavstalDev.nexus.config.main;

import com.github.TavstalDev.nexus.util.SetUtil;
import lombok.Getter;
import org.spongepowered.configurate.objectmapping.ConfigSerializable;
import org.spongepowered.configurate.objectmapping.meta.Comment;

import java.util.LinkedHashSet;

@Getter
@SuppressWarnings("FieldMayBeFinal")
@ConfigSerializable
public class AlertConfig {
    @Comment("Should alerts be enabled?")
    private boolean enabled;
    @Comment("Commands to be used to send alerts.")
    private LinkedHashSet<String> aliases;
    @Comment("Permission node required to send alerts.")
    private String permission;
    @Comment("Format of the alert message. Use {player} for the player's name and {message} for the alert message.")
    private String format;

    public AlertConfig() {
        enabled = true;
        aliases = SetUtil.of("alert", "ac", "announce");
        permission = "nexus.command.alert";
        format = "&8(&c<hover:show_text:'&cAlert'>\uD83D\uDCE3</hover>&8) &8» &f{message}";
    }

    public AlertConfig(boolean enabled, LinkedHashSet<String> aliases, String permission, String format) {
        this.enabled = enabled;
        this.aliases = aliases;
        this.permission = permission;
        this.format = format;
    }

}
