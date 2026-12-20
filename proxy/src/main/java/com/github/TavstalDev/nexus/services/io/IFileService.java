package com.github.TavstalDev.nexus.services.io;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.nio.file.Path;

/**
 * Simple file persistence helpers for YAML and JSON data.
 */
public interface IFileService {

    /**
     * Loads a YAML file or returns/saves the default value when missing/invalid.
     */
    <T> @Nullable T loadYml(@NotNull Path path, @NotNull T defaultValue);

    /**
     * Saves a value to a YAML file.
     */
    <T> void saveYml(@NotNull Path path, @NotNull T value);

    /**
     * Loads a JSON file or returns/saves the default value when missing/invalid.
     */
    <T> @Nullable T loadJson(@NotNull Path path, @NotNull T defaultValue);

    /**
     * Saves a value to a JSON file.
     */
    <T> void saveJson(@NotNull Path path, @NotNull T value);
}
