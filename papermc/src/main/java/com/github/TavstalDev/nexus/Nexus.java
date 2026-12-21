package com.github.TavstalDev.nexus;

import org.bukkit.plugin.java.JavaPlugin;

import java.util.logging.Logger;

/**
 * Paper-side companion plugin for Nexus.
 */
public final class Nexus extends JavaPlugin {
    private Logger logger;

    @Override
    public void onEnable() {
        logger = Logger.getLogger("nexus");
        logger.info("Successfully loaded.");
    }

    @Override
    public void onDisable() {
        logger.info("Successfully unloaded.");
    }
}
