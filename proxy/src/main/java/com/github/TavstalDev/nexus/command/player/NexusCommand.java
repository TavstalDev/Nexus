package com.github.TavstalDev.nexus.command.player;

import com.github.TavstalDev.nexus.NexusConstants;
import com.github.TavstalDev.nexus.command.CommandBase;
import com.github.TavstalDev.nexus.util.MessageUtils;

import java.util.Map;

/** {@inheritDoc} */
public class NexusCommand extends CommandBase {

    /**
     * Constructs a NexusCommand instance with predefined command details.
     */
    public NexusCommand() {
        super("nexus",
                "",
                "Main command for Nexus plugin.",
                "",
                new String[]{"nex"}
        );
    }

    /** {@inheritDoc} */
    @Override
    public void execute(final Invocation invocation) {
        var source = invocation.source();

        // Retrieve the plugin information messages.
        var header = messages.getInformation().getHeader();
        var body =  messages.getInformation().getContent();
        var footer =  messages.getInformation().getFooter();

        // Send the header, body (with version), and footer to the command source.
        MessageUtils.sendRichMsg(source, header);
        MessageUtils.sendRichMsg(source, body, Map.of(
                "version", NexusConstants.VERSION));
        MessageUtils.sendRichMsg(source, footer);
    }
}