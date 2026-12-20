package com.github.TavstalDev.nexus.services.commands;

/**
 * Service responsible for registering and unregistering plugin commands.
 */
public interface ICommandService {
    /**
     * Registers all enabled commands.
     */
    void registerAll();

    /**
     * Unregisters all registered commands.
     */
    void unregisterAll();

}
