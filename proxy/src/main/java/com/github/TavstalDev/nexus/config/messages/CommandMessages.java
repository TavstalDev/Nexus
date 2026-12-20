package com.github.TavstalDev.nexus.config.messages;

import com.github.TavstalDev.nexus.config.messages.commands.PlayerFindMessages;
import com.github.TavstalDev.nexus.config.messages.commands.PlayerReportMessages;
import com.github.TavstalDev.nexus.config.messages.commands.PlayerSendMessages;
import lombok.Getter;
import org.spongepowered.configurate.objectmapping.ConfigSerializable;

@Getter
@SuppressWarnings("FieldMayBeFinal")
@ConfigSerializable
public class CommandMessages {
    private String syntax = "%prefix% &cUsage: &7/%command% %syntax%";
    private String consoleOnly = "%prefix% &cThis command can only be run by the console.";
    private String playerOnly = "%prefix% &cThis command can only be run by a player.";
    private PlayerFindMessages playerFind = new PlayerFindMessages();
    private PlayerReportMessages playerReports = new PlayerReportMessages();
    private PlayerSendMessages playerSend = new PlayerSendMessages();
}
