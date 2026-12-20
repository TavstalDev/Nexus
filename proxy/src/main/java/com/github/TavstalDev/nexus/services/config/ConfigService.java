package com.github.TavstalDev.nexus.services.config;

import com.github.TavstalDev.nexus.Nexus;
import com.github.TavstalDev.nexus.config.Maintenance;
import com.github.TavstalDev.nexus.config.Messages;
import com.github.TavstalDev.nexus.config.Settings;
import com.github.TavstalDev.nexus.services.io.IFileService;
import com.github.TavstalDev.nexus.services.logger.INexusLogger;

import java.nio.file.Path;

/** {@inheritDoc} */
public class ConfigService implements IConfigService {
    private final INexusLogger logger;
    private final IFileService fileService;
    private final Path configPath;
    private final Path maintenancePath;
    private final Path messagesPath;
    private boolean firstLoad = true;

    private Settings settings = null;
    private Maintenance maintenanceSettings = null;
    private Messages messages = null;

    public ConfigService(INexusLogger loggerBase, IFileService fileService) {
        this.logger = loggerBase.withModule(ConfigService.class);
        this.fileService = fileService;
        var dataPath = Nexus.instance.getDataFolder();
        configPath = dataPath.resolve("config.yml");
        maintenancePath = dataPath.resolve("maintenance.json");
        messagesPath = dataPath.resolve("messages.yml");
        reload(EConfigType.ALL);
    }

    /** {@inheritDoc} */
    @Override
    public Settings getSettings() {
        return settings;
    }

    /** {@inheritDoc} */
    @Override
    public Messages getMessages() {
        return messages;
    }

    /** {@inheritDoc} */
    @Override
    public Maintenance getMaintenance() {
        return maintenanceSettings;
    }

    /** {@inheritDoc} */
    @Override
    public void saveMaintenance() {
        fileService.saveYml(maintenancePath, maintenanceSettings);
    }

    @Override
    public void reload(EConfigType type) {
        try {
            logger.info(firstLoad ? "Loading configuration..." : "Reloading configuration...");
            switch (type) {
                case ALL: {
                    reloadSettings();
                    reloadMaintenance();
                    reloadMessages();
                    break;
                }
                case PLUGIN: {
                    reloadSettings();
                    break;
                }
                case MAINTENANCE: {
                    reloadMaintenance();
                    break;
                }
                case MESSAGES: {
                    reloadMessages();
                    break;
                }
            }
        }
        finally {
            logger.info(firstLoad ? "Configuration successfully loaded." : "Configuration successfully reloaded.");
            firstLoad = false;
        }
    }

    private void reloadSettings() {
        settings = fileService.loadYml(configPath, new Settings());
    }

    private void reloadMaintenance() {
        maintenanceSettings = fileService.loadYml(maintenancePath, new Maintenance());
    }

    private void reloadMessages() {
        messages = fileService.loadYml(messagesPath, new Messages());
    }
}
