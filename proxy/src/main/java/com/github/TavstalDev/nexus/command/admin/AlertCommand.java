package com.github.TavstalDev.nexus.command.admin;

import com.github.TavstalDev.nexus.Nexus;
import com.github.TavstalDev.nexus.command.CommandBase;
import com.github.TavstalDev.nexus.util.MessageUtils;

import java.util.Map;

/** {@inheritDoc} */
public class AlertCommand extends CommandBase {

    public AlertCommand(String permission, String[] aliases) {
        super("alert",
                "<message>",
                "Broadcasts a message velocity wide.",
                permission,
                aliases
        );
    }

    /** {@inheritDoc} */
    @Override
    public void execute(final Invocation invocation) {
        var source = invocation.source();

        // Check if no arguments are provided and send a syntax error message.
        if (invocation.arguments().length == 0) {
            MessageUtils.sendRichMsg(source, messages.getCommands().getSyntax(), Map.of(
                    "syntax", this.syntax,
                    "command", this.baseCommand
            ));
            return;
        }

        // Retrieve the alert configuration and format the message.
        var config = settings.getAlert();
        String message = String.join(" ", invocation.arguments());
        String format = config.getFormat();
        var msg = MessageUtils.buildMessageComp(format, Map.of(
                "message", message
        ));

        // Broadcast the formatted message to all players.
        Nexus.instance.getProxy().getAllPlayers()
                .forEach(otherPlayer -> otherPlayer.sendMessage(msg));
    }
}
