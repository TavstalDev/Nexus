package com.github.TavstalDev.nexus.services.config;

import com.github.TavstalDev.nexus.config.Maintenance;
import com.github.TavstalDev.nexus.config.Messages;
import com.github.TavstalDev.nexus.config.Settings;

/**
 * Provides access to plugin configuration and handles reload/save operations.
 */
public interface IConfigService {

    /**
     * @return main plugin settings
     */
    Settings getSettings();

    /**
     * @return localized/configured messages
     */
    Messages getMessages();

    /**
     * @return maintenance configuration/state
     */
    Maintenance getMaintenance();

    /**
     * Saves maintenance configuration to disk.
     */
    void saveMaintenance();

    /**
     * Reloads configuration data.
     *
     * @param type which config to reload
     */
    void reload(EConfigType type);
}
