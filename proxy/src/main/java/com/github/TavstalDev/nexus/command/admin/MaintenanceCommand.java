package com.github.TavstalDev.nexus.command.admin;

import com.github.TavstalDev.nexus.Nexus;
import com.github.TavstalDev.nexus.command.CommandBase;
import com.github.TavstalDev.nexus.config.maintenance.MaintenancePlayer;
import com.github.TavstalDev.nexus.util.AdventureUtils;
import com.github.TavstalDev.nexus.util.MessageUtils;
import com.velocitypowered.api.proxy.Player;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

/** {@inheritDoc} */
public class MaintenanceCommand extends CommandBase {

    public MaintenanceCommand() {
        super("maintenance",
                "<add|remove|list|on|off|kickall>",
                "Toggles maintenance mode on or off.",
                "nexus.command.maintenance",
                new String[]{"maintain"}
        );
    }

    /** {@inheritDoc} */
    @Override
    public void execute(final Invocation invocation) {
        var source = invocation.source();
        if (invocation.arguments().length == 0) {
            MessageUtils.sendRichMsg(source, messages.getCommands().getSyntax(), Map.of(
                    "syntax", this.syntax,
                    "command", this.baseCommand
            ));
            return;
        }

        var subcommand = invocation.arguments()[0].toLowerCase();
        var config = configService.getMaintenance();
        switch (subcommand) {
            case "add": {
                // Adds a player to the maintenance whitelist.
                if (invocation.arguments().length != 2) {
                    MessageUtils.sendRichMsg(source, messages.getCommands().getSyntax(), Map.of(
                            "syntax", " add <player>",
                            "command", this.baseCommand
                    ));
                    return;
                }

                var playerName = invocation.arguments()[1];
                if (config.isPlayerAllowed(playerName)) {
                    MessageUtils.sendRichMsg(source, messages.getMaintenance().getPlayerAlreadyAllowed(), Map.of(
                            "player", playerName
                    ));
                    return;
                }

                if (source instanceof Player adder) {
                    config.addPlayer(playerName, adder);
                } else {
                    config.addPlayer(playerName);
                }
                configService.saveMaintenance();
                MessageUtils.sendRichMsg(source, messages.getMaintenance().getPlayerAdded(), Map.of(
                        "player", playerName
                ));
                break;
            }
            case "remove": {
                // Removes a player from the maintenance whitelist.
                if (invocation.arguments().length != 2) {
                    MessageUtils.sendRichMsg(source, messages.getCommands().getSyntax(), Map.of(
                            "syntax", " remove <player>",
                            "command", this.baseCommand
                    ));
                    return;
                }

                var playerName = invocation.arguments()[1];
                if (!config.isPlayerAllowed(playerName)) {
                    MessageUtils.sendRichMsg(source, messages.getMaintenance().getPlayerNotAllowed(), Map.of(
                            "player", playerName
                    ));
                    return;
                }

                config.removePlayer(playerName);
                configService.saveMaintenance();
                MessageUtils.sendRichMsg(source, messages.getMaintenance().getPlayerRemoved(), Map.of(
                        "player", playerName
                ));
                break;
            }
            case "list": {
                // Lists all players allowed during maintenance mode, paginated.
                int page = 1;
                if (invocation.arguments().length >= 2) {
                    try {
                        page = Integer.parseInt(invocation.arguments()[1]);
                        if (page < 1)
                            page = 1;
                    } catch (NumberFormatException e) {
                        MessageUtils.sendRichMsg(source, messages.getGeneral().getInvalidNumber(), Map.of(
                                "number", invocation.arguments()[1]
                        ));
                        return;
                    }
                }

                var allowedPlayers = config.getPlayers().toArray(new MaintenancePlayer[0]);
                if (allowedPlayers.length == 0) {
                    MessageUtils.sendRichMsg(source, messages.getMaintenance().getListEmpty());
                    return;
                }

                int itemsPerPage = 15;
                int totalPages = (int) Math.ceil((double) allowedPlayers.length / itemsPerPage);
                if (page > totalPages)
                    page = totalPages;

                MessageUtils.sendRichMsg(source, messages.getMaintenance().getListHeader());
                for (int i = 0; i < itemsPerPage; i++) {
                    int index = (page - 1) * itemsPerPage + i;
                    if (index >= allowedPlayers.length)
                        break;
                    String playerName = allowedPlayers[index].getName();
                    MessageUtils.sendRichMsg(source, messages.getMaintenance().getListFormat(), Map.of(
                            "player", playerName
                    ));
                }
                MessageUtils.sendRichMsg(source, messages.getMaintenance().getListFooter(), Map.of(
                        "current", page,
                        "max", totalPages
                ));
                break;
            }
            case "on": {
                // Enables maintenance mode.
                if (config.isEnabled()) {
                    MessageUtils.sendRichMsg(source, messages.getMaintenance().getAlreadyEnabled());
                    return;
                }

                config.setEnabled(true);
                if (source instanceof Player player) {
                    if (!config.isPlayerAllowed(player)) {
                        config.addPlayer(player.getUsername());
                    }
                }
                configService.saveMaintenance();
                MessageUtils.sendRichMsg(source, messages.getMaintenance().getEnabled());
                break;
            }
            case "off": {
                // Disables maintenance mode.
                if (!config.isEnabled()) {
                    MessageUtils.sendRichMsg(source, messages.getMaintenance().getAlreadyDisabled());
                    return;
                }

                config.setEnabled(false);
                configService.saveMaintenance();
                MessageUtils.sendRichMsg(source, messages.getMaintenance().getDisabled());
                break;
            }
            case "kickall": {
                // Kicks all players not on the maintenance whitelist.
                var serializedFormat = AdventureUtils.parse(String.join("\n", messages.getMaintenance().getKickMessage()), true);
                for (var player : Nexus.instance.getProxy().getAllPlayers()) {
                    if (!config.isPlayerAllowed(player)) {
                        player.disconnect(serializedFormat);
                    }
                }
                break;
            }
            default: {
                // Handles invalid subcommands.
                MessageUtils.sendRichMsg(source, messages.getCommands().getSyntax(), Map.of(
                        "syntax", this.syntax,
                        "command", this.baseCommand
                ));
                break;
            }
        }
    }

    /** {@inheritDoc} */
    @Override
    public CompletableFuture<List<String>> suggestAsync(Invocation invocation) {
        var args = invocation.arguments();
        switch (args.length) {
            case 0: {
                // Suggests all subcommands.
                List<String> commandList = new ArrayList<>(List.of("add", "remove", "list", "on", "off", "kickall"));
                return CompletableFuture.supplyAsync(() -> commandList);
            }
            case 1: {
                // Filters subcommands based on input.
                List<String> commandList = new ArrayList<>(List.of("add", "remove", "list", "on", "off", "kickall"));
                commandList.removeIf(cmd -> !cmd.toLowerCase().startsWith(args[0].toLowerCase()));
                return CompletableFuture.supplyAsync(() -> commandList);
            }
            case 2: {
                // Suggests player names for "add" or "remove" subcommands.
                String subcommand = args[0].toLowerCase();
                switch (subcommand) {
                    case "add": {
                        List<String> commandList = new ArrayList<>();
                        Nexus.instance.getProxy().getAllPlayers().forEach(x -> {
                            commandList.add(x.getUsername());
                        });
                        return CompletableFuture.supplyAsync(() -> commandList);
                    }
                    case "remove": {
                        List<String> commandList = new ArrayList<>();
                        var config = configService.getMaintenance();
                        var allowedPlayers = config.getPlayers().toArray(new MaintenancePlayer[0]);
                        for (var p : allowedPlayers) {
                            commandList.add(p.getName());
                        }
                        return CompletableFuture.supplyAsync(() -> commandList);
                    }
                }
            }
        }
        return super.suggestAsync(invocation);
    }
}