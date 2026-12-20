package com.github.TavstalDev.nexus.config.messages;

import lombok.Getter;
import org.spongepowered.configurate.objectmapping.ConfigSerializable;

import java.util.List;

@Getter
@SuppressWarnings("FieldMayBeFinal")
@ConfigSerializable
public class MaintenanceMessages {
    private String alreadyEnabled = "%prefix% &cMaintenance mode is already enabled.";
    private String alreadyDisabled = "%prefix% &cMaintenance mode is already disabled.";
    private String enabled = "%prefix% &aMaintenance mode has been enabled.";
    private String disabled = "%prefix% &aMaintenance mode has been disabled.";
    private List<String> kickMessage = List.of(
            "&c&lMaintenance Mode",
            "",
            "&7The server is currently under maintenance.",
            "&7Please try again later.",
            ""
    );
    private String playerAdded = "%prefix% &aPlayer &e%player% &ahas been added to the maintenance allow list.";
    private String playerRemoved = "%prefix% &aPlayer &e%player% &ahas been removed from the maintenance allow list.";
    private String playerAlreadyAllowed = "%prefix% &cPlayer &e%player% &cis already in the maintenance allow list.";
    private String playerNotAllowed = "%prefix% &cPlayer &e%player% &cis not in the maintenance allow list.";
    private String listEmpty = "%prefix% &cThe maintenance allow list is empty.";
    private String listHeader = "&8&m                               ";
    private String listFormat = "&e%player%";
    private String listFooter = "&8&m                               ";
}
