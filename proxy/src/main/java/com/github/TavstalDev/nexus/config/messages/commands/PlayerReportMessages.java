package com.github.TavstalDev.nexus.config.messages.commands;

import lombok.Getter;
import org.spongepowered.configurate.objectmapping.ConfigSerializable;

@Getter
@SuppressWarnings("FieldMayBeFinal")
@ConfigSerializable
public class PlayerReportMessages {
    private String self = "%prefix% &cYou cannot report yourself.";
    private String bypass = "%prefix% &cYou cannot report this player.";
    private String empty = "%prefix% &aThere are no reports.";
    private String count = "%prefix% &aThere are &e%count% &areports.";
    private String header = "&8&m                               ";
    private String format = "&e%player% &7reported &e%reported%&7, reason:\n&8- &f%reason%";
    private String footer = "&8&m                               ";
}
