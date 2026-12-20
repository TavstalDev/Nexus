package com.github.TavstalDev.nexus.config.messages.commands;

import lombok.Getter;
import org.spongepowered.configurate.objectmapping.ConfigSerializable;

@Getter
@SuppressWarnings("FieldMayBeFinal")
@ConfigSerializable
public class PlayerSendMessages {
    private String target = "%prefix% &aYou have been sent to &e%server%&a.";
    private String sender = "%prefix% &aYou have sent &e%player% &ato &e%server%&a.";
}
