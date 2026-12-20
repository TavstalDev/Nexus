package com.github.TavstalDev.nexus.command.player;

import com.google.common.cache.Cache;
import com.google.common.cache.CacheBuilder;
import com.velocitypowered.api.proxy.Player;
import com.github.TavstalDev.nexus.Nexus;
import com.github.TavstalDev.nexus.command.CommandBase;
import com.github.TavstalDev.nexus.util.MessageUtils;
import org.jetbrains.annotations.NotNull;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.TimeUnit;

/** {@inheritDoc} */
public class HelpopCommand extends CommandBase {
    private final Cache<@NotNull UUID, @NotNull LocalDateTime> cooldownCache;


    public HelpopCommand(String permission, String[] aliases) {
        super("helpop",
                "<message>",
                "Sends a help request to online staff members.",
                permission,
                aliases
        );
        long cooldownSeconds = settings.getHelpop().getCooldown();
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

        // Ensure the command has arguments.
        if (invocation.arguments().length == 0) {
            MessageUtils.sendRichMsg(source, messages.getCommands().getSyntax(), Map.of(
                    "syntax", this.syntax,
                    "command", this.baseCommand
            ));
            return;
        }

        // Retrieve the Helpop configuration.
        var config = settings.getHelpop();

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

        // Build the help request message.
        String message = String.join(" ", invocation.arguments());
        String format = config.getFormat();
        var msg = MessageUtils.buildMessageComp(format, Map.of(
                "player", player.getUsername(),
                "server", player.getCurrentServer().isPresent() ? player.getCurrentServer().get().getServerInfo().getName() : "?????",
                "message", message
        ));

        // Send the message to staff members and the player.
        String staffPermission = config.getStaffPermission();
        Nexus.instance.getProxy().getAllPlayers().stream()
                .filter(otherPlayer -> otherPlayer.hasPermission(staffPermission) || otherPlayer.equals(player))
                .forEach(otherPlayer -> otherPlayer.sendMessage(msg));
    }
}