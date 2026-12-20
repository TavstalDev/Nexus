package com.github.TavstalDev.nexus.config;

import com.github.TavstalDev.nexus.config.main.*;
import com.github.TavstalDev.nexus.config.main.pinger.ServerMotdConfig;
import com.github.TavstalDev.nexus.config.main.pinger.ServerSpooferConfig;
import lombok.Getter;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.configurate.objectmapping.ConfigSerializable;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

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
        this.lobbyServers = new LinkedHashSet<>(Set.of("lobby", "lobby2"));
        this.antiCrashHandler = new AntiCrashHandlerConfig();
        this.alert = new AlertConfig(
                true,
                new LinkedHashSet<>(Set.of("alert", "ac", "announce")),
                "nexus.alert.use",
                "&c<hover:show_text:'&cNetwork Alert'>Alert</hover> &8» &f%message%"
        );
        this.playerReport = new PlayerReportConfig(
                true,
                true,
                new LinkedHashSet<>(Set.of("report", "preport", "playerreport")),
                3,
                "&4&l[<hover:show_text:'&cPlayer Report'>Report</hover>]&r &2%player% &areported &2%reported% &8» &7%reason%",
                "nexus.report.use",
                "nexus.report.notify",
                "nexus.report.bypass",
                new LinkedHashSet<>(Set.of("Griefing", "Cheating", "Harassment", "Spamming", "Other"))
        );
        this.helpop = new HelpopConfig(
                true,
                new LinkedHashSet<>(Set.of("hc", "seekhelp", "sos", "staff", "admin")),
                "&e&l[HelpOp]&r &6%player% &7(%server%) &8» &f%message%",
                30,
                "nexus.helpop.use",
                "nexus.helpop.see"
        );
        this.customChats = new LinkedHashSet<>(Set.of(
                new CustomChatConfig(
                        true,
                        "staffchat",
                        true,
                        new LinkedHashSet<>(Set.of("staffchat", "sc", "schat")),
                        true,
                        "nexus.staffchat",
                        "<hover:show_text:'&cStaff Chat'>&c&l[S]</hover>&r &7%player%&8: &f%message%"
                ),
                new CustomChatConfig(
                        false,
                        "adminchat",
                        false,
                        new LinkedHashSet<>(Set.of("adminchat", "ac", "achat")),
                        true,
                        "nexus.adminchat",
                        "<hover:show_text:'&4Admin Chat'>&4&l[A]</hover> &7%player%&8: &f%message%"
                )));
        this.serverPinger = new ServerPingerConfig(
                true,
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
