package com.github.TavstalDev.nexus.command.admin;

import com.github.TavstalDev.nexus.Nexus;
import com.github.TavstalDev.nexus.command.CommandBase;
import com.github.TavstalDev.nexus.util.MessageUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

/** {@inheritDoc} */
public class FindPlayerCommand extends CommandBase {

    /**
     * Constructs a FindPlayerCommand instance with predefined command details.
     */
    public FindPlayerCommand() {
        super("findplayer",
                "<player>",
                "Finds which server a player is on.",
                "nexus.command.findplayer",
                new String[]{"whereis", "where"}
        );
    }

    /** {@inheritDoc} */
    @Override
    public void execute(final Invocation invocation) {
        var source = invocation.source();

        // Check if the correct number of arguments is provided.
        if (invocation.arguments().length != 1) {
            MessageUtils.sendRichMsg(source, messages.getCommands().getSyntax(), Map.of(
                    "syntax", this.syntax,
                    "command", this.baseCommand
            ));
            return;
        }

        // Retrieve the player name from the arguments.
        var playerName = invocation.arguments()[0];
        var player = Nexus.instance.getProxy().getPlayer(playerName).orElse(null);

        // Handle the case where the player is not found.
        if (player == null) {
            MessageUtils.sendRichMsg(source, messages.getGeneral().getPlayerNotFound());
            return;
        }

        // Retrieve the server the player is currently on.
        var server = player.getCurrentServer().orElse(null);
        if (server == null) {
            MessageUtils.sendRichMsg(source, messages.getCommands().getPlayerFind().getUnknown(), Map.of(
                    "player", player.getUsername()
            ));
        } else {
            MessageUtils.sendRichMsg(source, messages.getCommands().getPlayerFind().getFormat(), Map.of(
                    "player", player.getUsername(),
                    "server", server.getServer().getServerInfo().getName()
            ));
        }
    }

    /** {@inheritDoc} */
    @Override
    public CompletableFuture<List<String>> suggestAsync(Invocation invocation) {
        var args = invocation.arguments();

        // Handle suggestions based on the number of arguments provided.
        switch (args.length) {
            case 0: {
                List<String> commandList = new ArrayList<>();
                Nexus.instance.getProxy().getAllPlayers().forEach(x -> {
                    commandList.add(x.getUsername());
                });
                return CompletableFuture.supplyAsync(() -> commandList);
            }
            case 1: {
                List<String> commandList = new ArrayList<>();
                Nexus.instance.getProxy().getAllPlayers().forEach(x -> {
                    commandList.add(x.getUsername());
                });
                // Filter suggestions based on the input.
                commandList.removeIf(cmd -> !cmd.toLowerCase().startsWith(args[0].toLowerCase()));
                return CompletableFuture.supplyAsync(() -> commandList);
            }
        }
        return super.suggestAsync(invocation);
    }
}