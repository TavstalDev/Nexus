package com.github.TavstalDev.nexus.command;

import com.github.TavstalDev.nexus.Nexus;
import com.github.TavstalDev.nexus.services.customChat.ICustomChatService;
import com.github.TavstalDev.nexus.util.MessageUtils;
import com.velocitypowered.api.proxy.Player;
import lombok.SneakyThrows;

import java.util.Map;

/**
 * The CustomChatCommand class handles custom chat commands, allowing players to send
 * messages to specific chat channels or toggle their participation in those channels.
 */
public class CustomChatCommand extends CommandBase {
    private final ICustomChatService customChatService;

    /**
     * The name of the custom chat channel associated with this command.
     */
    private final String chatName;

    /**
     * Constructs a CustomChatCommand instance with the specified chat name, base command,
     * permission, and aliases.
     *
     * @param chatName    The name of the custom chat channel.
     * @param baseCommand The base name of the command.
     * @param permission  The permission required to execute the command.
     * @param aliases     An array of aliases for the command.
     */
    @SneakyThrows
    public CustomChatCommand(String chatName, String baseCommand, String permission, String[] aliases) {
        super(baseCommand,
                " <message>",
                "",
                permission,
                aliases
        );
        this.chatName = chatName;
        this.customChatService = Nexus.instance.getRequiredService(ICustomChatService.class);
    }

    /**
     * Executes the custom chat command. Handles sending messages to the custom chat channel
     * or toggling the player's participation in the channel.
     *
     * @param invocation The invocation context of the command, containing the source
     *                   and arguments.
     */
    @Override
    public void execute(final Invocation invocation) {
        var source = invocation.source();

        // Ensure the command source is a player.
        if (!(source instanceof Player player)) {
            MessageUtils.sendRichMsg(source, messages.getCommands().getPlayerOnly());
            return;
        }

        // Retrieve the custom chat configuration by name.
        var customChat = settings.getCustomChatByName(chatName);
        if (customChat == null) {
            MessageUtils.sendRichMsg(source, messages.getGeneral().getErrorOccurred());
            return;
        }

        var args = invocation.arguments();

        // Handle the case where no message is provided.
        if (args.length < 1) {
            if (!customChat.isAllowToggle()) {
                MessageUtils.sendRichMsg(source, messages.getCommands().getSyntax(), Map.of(
                        "syntax", this.syntax,
                        "command", this.baseCommand
                ));
                return;
            }
            // Toggle the player's participation in the custom chat channel.
            customChatService.toggleChat(player, chatName);
            return;
        }

        // Retrieve custom chat settings.
        boolean requiredPermission = customChat.isRequirePermission();
        String chatPermission = customChat.getPermission();
        String format = customChat.getFormat();

        // Build the message to be sent to the custom chat channel.
        var message = String.join(" ", args);
        var msg = MessageUtils.buildMessageComp(format, Map.of(
                "player", player.getUsername(),
                "message", message
        ));

        // Send the message to all players in the custom chat channel.
        Nexus.instance.getProxy().getAllPlayers().stream()
                .filter(otherPlayer -> (!requiredPermission || otherPlayer.hasPermission(chatPermission)) || otherPlayer.equals(player))
                .forEach(otherPlayer -> otherPlayer.sendMessage(msg));
    }
}