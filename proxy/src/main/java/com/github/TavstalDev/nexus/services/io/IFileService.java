package com.github.TavstalDev.nexus.services.io;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.nio.file.Path;

public interface IFileService {

    <T> @Nullable T loadYml(@NotNull Path path, @NotNull T defaultValue);

    <T> void saveYml(@NotNull Path path, @NotNull T value);

    <T> @Nullable T loadJson(@NotNull Path path, @NotNull T defaultValue);

    <T> void saveJson(@NotNull Path path, @NotNull T value);
}
