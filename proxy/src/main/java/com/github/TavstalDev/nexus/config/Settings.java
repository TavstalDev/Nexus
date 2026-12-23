package com.github.TavstalDev.nexus.config;

import com.github.TavstalDev.nexus.config.main.*;
import com.github.TavstalDev.nexus.util.SetUtil;
import lombok.Getter;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.configurate.objectmapping.ConfigSerializable;

import java.util.LinkedHashSet;

@Getter
@ConfigSerializable
public class Settings {
    private final boolean debug;
    private final String prefix;

    private final AntiCrashHandlerConfig antiCrashHandler;

    private final AlertConfig alert;

    private final PlayerReportConfig playerReport;

    private final HelpopConfig helpop;

    private final LinkedHashSet<CustomChatConfig> customChats;

    private final ServerPingerConfig serverPinger;

    public Settings() {
        this.debug = false;
        this.prefix = "&3Nexus &8»&r";
        this.antiCrashHandler = new AntiCrashHandlerConfig();
        this.alert = new AlertConfig();
        this.playerReport = new PlayerReportConfig();
        this.helpop = new HelpopConfig();
        this.customChats = SetUtil.of(
                new CustomChatConfig(
                        true,
                        "staffchat",
                        true,
                        SetUtil.of("staffchat", "sc", "schat"),
                        true,
                        "nexus.customchat.staff",
                        "<hover:show_text:'&cStaff Chat'>&c&l[S]</hover>&r &7%player%&8: &f%message%"
                ),
                new CustomChatConfig(
                        false,
                        "adminchat",
                        false,
                        SetUtil.of("adminchat", "ac", "achat"),
                        true,
                        "nexus.customchat.admin",
                        "<hover:show_text:'&4Admin Chat'>&4&l[A]</hover> &7%player%&8: &f%message%"
                ));
        this.serverPinger = new ServerPingerConfig();
    }

    public @Nullable CustomChatConfig getCustomChatByName(String name) {
        for (CustomChatConfig chat : customChats) {
            if (chat.getChatName().equalsIgnoreCase(name)) {
                return chat;
            }
        }
        return null;
    }

}
