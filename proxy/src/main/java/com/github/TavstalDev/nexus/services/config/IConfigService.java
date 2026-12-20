package com.github.TavstalDev.nexus.services.config;

import com.github.TavstalDev.nexus.config.Maintenance;
import com.github.TavstalDev.nexus.config.Messages;
import com.github.TavstalDev.nexus.config.Settings;

public interface IConfigService {

    Settings getSettings();

    Messages getMessages();

    Maintenance getMaintenance();

    void saveMaintenance();

    void reload(EConfigType type);
}
