package com.github.TavstalDev.nexus.command.player;

import com.github.TavstalDev.nexus.services.reports.IPlayerReportService;
import com.google.common.cache.Cache;
import com.google.common.cache.CacheBuilder;
import com.velocitypowered.api.proxy.Player;
import com.github.TavstalDev.nexus.Nexus;
import com.github.TavstalDev.nexus.command.CommandBase;
import com.github.TavstalDev.nexus.config.reporting.Report;
import com.github.TavstalDev.nexus.util.MessageUtils;
import lombok.SneakyThrows;
import org.jetbrains.annotations.NotNull;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;

/** {@inheritDoc} */
public class ReportCommand extends CommandBase {
    private final IPlayerReportService playerReportService;
    private final Cache<@NotNull UUID, @NotNull LocalDateTime> cooldownCache;

    @SneakyThrows
    public ReportCommand(String permission, String[] aliases) {
        super("report",
                "<player> <reason>",
                "Report a player for misconduct.",
                permission,
                aliases
        );
        this.playerReportService = Nexus.instance.getRequiredService(IPlayerReportService.class);
        long cooldownSeconds = settings.getPlayerReport().getCooldown();
        this.cooldownCache = CacheBuilder.newBuilder()
                .expireAfterWrite(cooldownSeconds, TimeUnit.SECONDS)
                .build();
    }

    /** {@inheritDoc} */
    @Override
    public void execute(final Invocation invocation) {
        var source = invocation.source();

        // Ensure the command source is a player.
        if (!(source instanceof Player player)) {
            MessageUtils.sendRichMsg(source, messages.getCommands().getPlayerOnly());
            return;
        }

        var args = invocation.arguments();

        // Ensure the correct number of arguments is provided.
        if (args.length < 2) {
            MessageUtils.sendRichMsg(source, messages.getCommands().getSyntax(), Map.of(
                    "syntax", this.syntax,
                    "command", this.baseCommand)
            );
            return;
        }

        // Retrieve the reported player from the arguments.
        Player reported = Nexus.instance.getProxy().getPlayer(args[0]).orElse(null);
        if (reported == null) {
            MessageUtils.sendRichMsg(source, messages.getGeneral().getPlayerNotFound(), Map.of(
                    "player", args[0]
            ));
            return;
        }

        // Prevent players from reporting themselves.
        if (reported.equals(player)) {
            MessageUtils.sendRichMsg(source, messages.getCommands().getPlayerReports().getSelf());
            return;
        }

        // Retrieve the report configuration.
        var config = settings.getPlayerReport();

        // Prevent reporting players with bypass permission.
        if (reported.hasPermission(config.getBypassPermission())) {
            MessageUtils.sendRichMsg(source, messages.getCommands().getPlayerReports().getBypass());
            return;
        }

        // Check if the player is on cooldown.
        if (config.getCooldown() > 0) {
            var nextAllowedUseTime = cooldownCache.getIfPresent(player.getUniqueId());
            if (nextAllowedUseTime != null) {
                if (LocalDateTime.now().isBefore(nextAllowedUseTime)) {
                    long timeLeft = Duration.between(LocalDateTime.now(), nextAllowedUseTime).getSeconds();
                    MessageUtils.sendRichMsg(source, messages.getGeneral().getCooldown(), Map.of(
                            "time", String.valueOf(timeLeft)
                    ));
                    return;
                }
            }
            // Update the cooldown cache with the next allowed usage time.
            cooldownCache.put(player.getUniqueId(), LocalDateTime.now().plusSeconds(config.getCooldown()));
        }

        // Build the report reason and format the message.
        String reason = String.join(" ", Arrays.copyOfRange(args, 1, args.length));
        String format = config.getFormat();

        String reporterName = player.getUsername();
        String reportedName = reported.getUsername();
        String serverName = player.getCurrentServer().isPresent() ? player.getCurrentServer().get().getServerInfo().getName() : "?????";

        playerReportService.add(new Report(reporterName, player.getUniqueId(), reportedName, reported.getUniqueId(), reason, serverName, System.currentTimeMillis()));

        // Notify staff members and the reporting player about the report.
        var msg = MessageUtils.buildMessageComp(format, Map.of(
                "player", reporterName,
                "reported", reportedName,
                "server", serverName,
                "reason", reason
        ));
        String staffPermission = config.getNotifyPermission();
        Nexus.instance.getProxy().getAllPlayers().stream()
                .filter(otherPlayer -> otherPlayer.hasPermission(staffPermission) || otherPlayer.equals(player))
                .forEach(otherPlayer -> otherPlayer.sendMessage(msg));
    }

    /** {@inheritDoc} */
    @Override
    public CompletableFuture<List<String>> suggestAsync(Invocation invocation) {
        var args = invocation.arguments();
        if (args.length != 2) {
            return super.suggestAsync(invocation);
        }

        // Suggest report templates based on the current input.
        List<String> commandList = new ArrayList<>(settings.getPlayerReport().getReportTemplates());
        commandList.removeIf(cmd -> !cmd.toLowerCase().startsWith(args[1].toLowerCase()));
        return CompletableFuture.supplyAsync(() -> commandList);
    }
}