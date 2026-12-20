package com.github.TavstalDev.nexus.command;

import com.github.TavstalDev.nexus.config.Messages;
import com.github.TavstalDev.nexus.config.Settings;
import com.github.TavstalDev.nexus.services.config.IConfigService;
import com.github.TavstalDev.nexus.services.logger.INexusLogger;
import com.velocitypowered.api.command.CommandManager;
import com.velocitypowered.api.command.CommandMeta;
import com.velocitypowered.api.command.SimpleCommand;
import com.github.TavstalDev.nexus.Nexus;
import lombok.SneakyThrows;

/**
 * The CommandBase class serves as an abstract base for all commands in the Nexus plugin.
 * It provides common functionality such as command registration, unregistration, and permission checks.
 */
public abstract class CommandBase implements SimpleCommand {
    protected final INexusLogger logger;
    protected final IConfigService configService;
    protected final Settings settings;
    protected final Messages messages;

    /**
     * The base name of the command.
     */
    protected String baseCommand;

    /**
     * The syntax of the command, describing its usage.
     */
    protected String syntax;

    /**
     * A brief description of the command.
     */
    protected String description;

    /**
     * The permission required to execute the command.
     */
    protected String permission;

    /**
     * An array of aliases for the command.
     */
    protected String[] aliases;

    /**
     * Constructs a CommandBase instance with the specified command details.
     *
     * @param baseCommand The base name of the command.
     * @param syntax      The syntax of the command.
     * @param description A brief description of the command.
     * @param permission  The permission required to execute the command.
     * @param aliases     An array of aliases for the command.
     */
    @SneakyThrows
    public CommandBase(String baseCommand, String syntax, String description, String permission, String[] aliases) {
        this.baseCommand = baseCommand;
        this.syntax = syntax;
        this.description = description;
        this.permission = permission;
        this.aliases = aliases;
        this.logger = Nexus.instance.getService(INexusLogger.class);
        this.configService = Nexus.instance.getRequiredService(IConfigService.class);
        settings = configService.getSettings();
        messages = configService.getMessages();
    }

    /**
     * Registers the command with the Velocity command manager.
     */
    public void register() {
        CommandManager commandManager = Nexus.instance.getProxy().getCommandManager();
        CommandMeta commandMeta = commandManager.metaBuilder(baseCommand)
                .aliases(aliases)
                .plugin(Nexus.instance)
                .build();
        commandManager.register(commandMeta, this);
        logger.debug("Registered command: " + baseCommand);
    }

    /**
     * Unregisters the command from the Velocity command manager.
     */
    public void unregister() {
        CommandManager commandManager = Nexus.instance.getProxy().getCommandManager();
        commandManager.unregister(baseCommand);
        logger.debug("Unregistered command: " + baseCommand);
    }

    /**
     * Checks if the command source has the required permission to execute the command.
     *
     * @param invocation The invocation context of the command, containing the source and arguments.
     * @return True if the source has the required permission, or if no permission is required; otherwise, false.
     */
    @Override
    public boolean hasPermission(final Invocation invocation) {
        if (permission == null || permission.isEmpty()) {
            return true;
        }
        return invocation.source().hasPermission(permission);
    }
}