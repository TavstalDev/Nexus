package com.github.TavstalDev.nexus.config.messages.commands;

import lombok.Getter;
import org.spongepowered.configurate.objectmapping.ConfigSerializable;

@Getter
@SuppressWarnings("FieldMayBeFinal")
@ConfigSerializable
public class PlayerFindMessages {
    private String format = "%prefix% &a%player% is on &e%server%&a.";
    private String unknown = "%prefix% &cCould not determine the server of %player%.";
}
