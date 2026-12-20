package com.github.TavstalDev.nexus.services.commands;

import com.github.TavstalDev.nexus.command.CommandBase;
import com.github.TavstalDev.nexus.command.CustomChatCommand;
import com.github.TavstalDev.nexus.command.admin.AlertCommand;
import com.github.TavstalDev.nexus.command.admin.FindPlayerCommand;
import com.github.TavstalDev.nexus.command.admin.MaintenanceCommand;
import com.github.TavstalDev.nexus.command.admin.SendPlayerCommand;
import com.github.TavstalDev.nexus.command.player.HelpopCommand;
import com.github.TavstalDev.nexus.command.player.NexusCommand;
import com.github.TavstalDev.nexus.command.player.ReportCommand;
import com.github.TavstalDev.nexus.command.staff.ReportListCommand;
import com.github.TavstalDev.nexus.command.staff.StaffListCommand;
import com.github.TavstalDev.nexus.config.Settings;
import com.github.TavstalDev.nexus.services.config.IConfigService;
import com.github.TavstalDev.nexus.services.logger.INexusLogger;

import java.util.HashSet;
import java.util.Set;

/** {@inheritDoc} */
public class CommandService implements ICommandService {
    private final INexusLogger logger;
    private final Settings config;
    private final Set<CommandBase> registered = new HashSet<>();

    public CommandService(INexusLogger loggerBase, IConfigService configService) {
        this.logger = loggerBase.withModule(CommandService.class);
        this.config = configService.getSettings();
    }

    /** {@inheritDoc} */
    @Override
    public void registerAll() {
        registered.clear();
        // Main command
        registered.add(new NexusCommand());

        // Helpop command
        var helpopConfig = config.getHelpop();
        if (helpopConfig.isEnabled()) {
            registered.add(new HelpopCommand(helpopConfig.getPermission(), helpopConfig.getAliases().toArray(new String[0])));
        }

        // Report command
        var reportConfig = config.getPlayerReport();
        if (reportConfig.isEnabled()) {
            registered.add(new ReportCommand(reportConfig.getPermission(), reportConfig.getAliases().toArray(new String[0])));
            registered.add(new ReportListCommand());
        }

        // Custom chat commands
        var customChats = config.getCustomChats();
        for (var customChat : customChats) {
            if (customChat.isEnabled()) {
                registered.add(new CustomChatCommand(
                        customChat.getChatName(),
                        customChat.getCommands().iterator().next(),
                        customChat.getPermission(),
                        customChat.getCommands().stream().skip(1).toArray(String[]::new)
                ));
            }
        }
        // Staff list command
        registered.add(new StaffListCommand());
        // Alert Command
        var alertConfig = config.getAlert();
        if (alertConfig.isEnabled()) {
            registered.add(new AlertCommand(alertConfig.getPermission(), alertConfig.getAliases().toArray(new String[0])));
        }
        // Maintenance Command
        registered.add(new MaintenanceCommand());
        // Find player command
        registered.add(new FindPlayerCommand());
        // Send player command
        registered.add(new SendPlayerCommand());

        // Register each command in the set.
        for (CommandBase command : registered)
            command.register();
        logger.info(String.format("Registered %s commands.", registered.size()));
    }

    /** {@inheritDoc} */
    @Override
    public void unregisterAll() {
        for (CommandBase command : registered)
            command.unregister();
        logger.info(String.format("Unregistered %s commands.", registered.size()));
        registered.clear();
    }
}
