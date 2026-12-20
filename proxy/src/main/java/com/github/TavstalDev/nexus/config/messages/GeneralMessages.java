package com.github.TavstalDev.nexus.config.messages;

import lombok.Getter;
import org.spongepowered.configurate.objectmapping.ConfigSerializable;

@Getter
@SuppressWarnings("FieldMayBeFinal")
@ConfigSerializable
public class GeneralMessages {
    private String noPermission = "%prefix% &cYou do not have permission to do this.";
    private String playerNotFound = "%prefix% &cPlayer not found.";
    private String reloadComplete = "%prefix% &aConfiguration reloaded.";
    private String featureDisabled = "%prefix% &cThis feature is disabled.";
    private String cooldown = "%prefix% &cYou must wait &e%time% &cseconds before using this command again.";
    private String errorOccurred = "%prefix% &cAn error occurred while executing the command.";
    private String invalidSyntax = "%prefix% &cInvalid command syntax. Use &e%syntax%&c.";
    private String invalidServer = "%prefix% &cThe specified server does not exist.";
    private String invalidNumber = "%prefix% &cThe provided value is not a valid number.";
}
