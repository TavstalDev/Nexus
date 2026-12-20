package com.github.TavstalDev.nexus.config.messages;

import lombok.Getter;
import org.spongepowered.configurate.objectmapping.ConfigSerializable;

@Getter
@SuppressWarnings("FieldMayBeFinal")
@ConfigSerializable
public class CustomChatMessages {
    private String noPermission = "%prefix% &cYou do not have permission to use this chat.";
    private String toggleOn = "%prefix% &aYou have toggled &e%chat% &achat on.";
    private String toggleOff = "%prefix% &aYou have toggled &e%chat% &cchat off.";
    private String switchedTo = "%prefix% &aYou have switched to &e%chat% &achat.";
}
