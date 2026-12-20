package com.github.TavstalDev.nexus.command.admin;

import com.github.TavstalDev.nexus.Nexus;
import com.github.TavstalDev.nexus.command.CommandBase;
import com.github.TavstalDev.nexus.util.MessageUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

/** {@inheritDoc} */
public class SendPlayerCommand extends CommandBase {

    public SendPlayerCommand() {
        super("sendplayer",
                "<player> <server>",
                "Sends a player to a specified server.",
                "nexus.command.sendplayer",
                new String[]{"moveplayer"}
        );
    }

    /** {@inheritDoc} */
    @Override
    public void execute(final Invocation invocation) {
        var source = invocation.source();

        // Check if the correct number of arguments is provided.
        if (invocation.arguments().length != 2) {
            MessageUtils.sendRichMsg(source, messages.getCommands().getSyntax(), Map.of(
                    "syntax", this.syntax,
                    "command", this.baseCommand
            ));
            return;
        }

        // Retrieve the target player from the arguments.
        var playerName = invocation.arguments()[0];
        var targetPlayer = Nexus.instance.getProxy().getPlayer(playerName).orElse(null);
        if (targetPlayer == null) {
            MessageUtils.sendRichMsg(source, messages.getGeneral().getPlayerNotFound());
            return;
        }

        // Retrieve the target server from the arguments.
        var serverName = invocation.arguments()[1];
        var server = Nexus.instance.getProxy().getServer(serverName).orElse(null);
        if (server == null) {
            MessageUtils.sendRichMsg(source, messages.getGeneral().getInvalidServer(), Map.of(
                    "server", serverName
            ));
            return;
        }

        // Notify the target player and the command source about the server transfer.
        MessageUtils.sendRichMsg(targetPlayer, messages.getCommands().getPlayerSend().getTarget(), Map.of(
                "server", server.getServerInfo().getName())
        );
        MessageUtils.sendRichMsg(source, messages.getCommands().getPlayerSend().getSender(), Map.of(
                "player", targetPlayer.getUsername(),
                "server", server.getServerInfo().getName()
        ));

        // Schedule the server transfer task.
        Nexus.instance.getProxy().getScheduler().buildTask(Nexus.instance, () -> {
            targetPlayer.createConnectionRequest(server).fireAndForget();
        }).schedule();
    }

    /** {@inheritDoc} */
    @Override
    public CompletableFuture<List<String>> suggestAsync(Invocation invocation) {
        var args = invocation.arguments();
        switch (args.length) {
            case 0: {
                // Suggests all online player names.
                List<String> commandList = new ArrayList<>();
                Nexus.instance.getProxy().getAllPlayers().forEach(x -> {
                    commandList.add(x.getUsername());
                });
                return CompletableFuture.supplyAsync(() -> commandList);
            }
            case 1: {
                // Filters player name suggestions based on input.
                List<String> commandList = new ArrayList<>();
                Nexus.instance.getProxy().getAllPlayers().forEach(x -> {
                    commandList.add(x.getUsername());
                });
                commandList.removeIf(cmd -> !cmd.toLowerCase().startsWith(args[0].toLowerCase()));
                return CompletableFuture.supplyAsync(() -> commandList);
            }
            case 2: {
                // Suggests server names for the second argument.
                List<String> commandList = new ArrayList<>();
                Nexus.instance.getProxy().getAllServers().forEach(x -> {
                    commandList.add(x.getServerInfo().getName());
                });
                commandList.removeIf(cmd -> !cmd.toLowerCase().startsWith(args[1].toLowerCase()));
                return CompletableFuture.supplyAsync(() -> commandList);
            }
        }
        return super.suggestAsync(invocation);
    }
}