package com.github.TavstalDev.nexus.config;

import com.github.TavstalDev.nexus.config.main.*;
import com.github.TavstalDev.nexus.config.main.pinger.ServerMotdConfig;
import com.github.TavstalDev.nexus.config.main.pinger.ServerSpooferConfig;
import com.github.TavstalDev.nexus.util.SetUtil;
import lombok.Getter;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.configurate.objectmapping.ConfigSerializable;

import java.util.LinkedHashSet;
import java.util.List;

@Getter
@ConfigSerializable
public class Settings {
    private final boolean debug;
    private final String prefix;

    private final LinkedHashSet<String> lobbyServers;

    private final AntiCrashHandlerConfig antiCrashHandler;

    private final AlertConfig alert;

    private final PlayerReportConfig playerReport;

    private final HelpopConfig helpop;

    private final LinkedHashSet<CustomChatConfig> customChats;

    private final ServerPingerConfig serverPinger;

    public Settings() {
        this.debug = false;
        this.prefix = "&3Nexus &8»&r";
        this.lobbyServers = SetUtil.of("lobby1", "lobby2");
        this.antiCrashHandler = new AntiCrashHandlerConfig();
        this.alert = new AlertConfig(
                true,
                SetUtil.of("alert", "announce"),
                "nexus.command.alert",
                "&c<hover:show_text:'&cNetwork Alert'>Alert</hover> &8» &f%message%"
        );
        this.playerReport = new PlayerReportConfig(
                true,
                true,
                SetUtil.of("report", "preport", "playerreport"),
                3,
                "&4&l[<hover:show_text:'&cPlayer Report'>Report</hover>]&r &2%player% &areported &2%reported% &8» &7%reason%",
                "nexus.report.use",
                "nexus.report.notify",
                "nexus.report.bypass",
                SetUtil.of("Griefing", "Cheating", "Harassment", "Spamming", "Other")
        );
        this.helpop = new HelpopConfig(
                true,
                SetUtil.of("hop", "hc", "seekhelp", "sos", "staff", "admin"),
                "&e&l[HelpOp]&r &6%player% &7(%server%) &8» &f%message%",
                30,
                "nexus.helpop.use",
                "nexus.helpop.see"
        );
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
        this.serverPinger = new ServerPingerConfig(
                false,
                List.of(new ServerMotdConfig("&b&lExample &8[&31.21.х&8]", "&8> &7Welcome to the &bExample&7 network!")),
                new ServerSpooferConfig()
        );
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
