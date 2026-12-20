package com.github.TavstalDev.nexus.config.messages;

import lombok.Getter;
import org.spongepowered.configurate.objectmapping.ConfigSerializable;

@Getter
@SuppressWarnings("FieldMayBeFinal")
@ConfigSerializable
public class InformationMessages {
    private String header = "&8&m                               ";
    private String content = "&7Running &b&lNexus&r &bv%version%\n&7The core velocity management plugin of MyNetwork.\n\n&7Developed by &bTavstal.";
    private String footer = "&8&m                               ";
}
