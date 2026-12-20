package com.github.TavstalDev.nexus.config;

import com.github.TavstalDev.nexus.config.messages.*;
import lombok.Getter;
import org.spongepowered.configurate.objectmapping.ConfigSerializable;

@Getter
@SuppressWarnings("FieldMayBeFinal")
@ConfigSerializable
public class Messages {
    private GeneralMessages general = new GeneralMessages();
    private CustomChatMessages customChat = new CustomChatMessages();
    private MaintenanceMessages maintenance = new MaintenanceMessages();
    private StaffMessages staff = new StaffMessages();
    private InformationMessages information = new InformationMessages();
    private CommandMessages commands = new CommandMessages();
}