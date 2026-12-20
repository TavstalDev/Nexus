package com.github.TavstalDev.nexus.services.io;

import com.github.TavstalDev.nexus.services.logger.INexusLogger;
import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.spongepowered.configurate.CommentedConfigurationNode;
import org.spongepowered.configurate.gson.GsonConfigurationLoader;
import org.spongepowered.configurate.yaml.NodeStyle;
import org.spongepowered.configurate.yaml.YamlConfigurationLoader;

import java.nio.file.Path;

/** {@inheritDoc} */
public class FileService implements IFileService {
    private final INexusLogger logger;

    public FileService(INexusLogger loggerBase) {
        this.logger = loggerBase.withModule(FileService.class);
    }

    /** {@inheritDoc} */
    @Override
    public @Nullable <T> T loadYml(@NotNull Path path, @NonNull T defaultValue) {
        final String name = path.getFileName().toString();
        final YamlConfigurationLoader loader = YamlConfigurationLoader.builder()
                .path(path)
                .indent(2)
                .nodeStyle(NodeStyle.BLOCK)
                .build();
        try {
            final CommentedConfigurationNode node = loader.load();

            @SuppressWarnings("unchecked")
            T value = (T)node.get(defaultValue.getClass());
            if (value == null) {
                saveYml(path, defaultValue);
                logger.error(String.format("Failed to load %s, using default value.", name));
                return defaultValue;
            }

            loader.save(node);
            logger.debug(String.format("Loaded %s successfully.", name));
            return value;
        } catch (Exception ex) {
            logger.error(String.format("Failed to load %s", name), ex);
            return null;
        }
    }

    /** {@inheritDoc} */
    @Override
    public <T> void saveYml(@NotNull Path path, @NonNull T value) {
        final String name = path.getFileName().toString();
        final  YamlConfigurationLoader loader = YamlConfigurationLoader.builder()
                .path(path)
                .build();

        try {
            final CommentedConfigurationNode node = loader.createNode();
            node.set(value.getClass(), value);
            loader.save(node);
            logger.debug(String.format("Saved %s successfully.", name));
        } catch (Exception ex) {
            logger.error(String.format("Failed to save %s.", name), ex);
        }
    }

    /** {@inheritDoc} */
    @Override
    public @Nullable <T> T loadJson(@NotNull Path path, @NonNull T defaultValue) {
        final String name = path.getFileName().toString();
        final GsonConfigurationLoader loader = GsonConfigurationLoader.builder()
                .path(path)
                .build();
        try {
            final var node = loader.load();

            @SuppressWarnings("unchecked")
            T value = (T)node.get(defaultValue.getClass());
            if (value == null) {
                saveJson(path, defaultValue);
                logger.error(String.format("Failed to load %s, using default value.", name));
                return defaultValue;
            }

            loader.save(node);
            logger.debug(String.format("Loaded %s successfully.", name));
            return value;
        } catch (Exception ex) {
            logger.error(String.format("Failed to load %s", name), ex);
            return null;
        }
    }

    /** {@inheritDoc} */
    @Override
    public <T> void saveJson(@NotNull Path path, @NonNull T value) {
        final String name = path.getFileName().toString();
        final GsonConfigurationLoader loader = GsonConfigurationLoader.builder()
                .path(path)
                .build();
        try {
            final var node = loader.createNode();
            node.set(value.getClass(), value);
            loader.save(node);
            logger.debug(String.format("Saved %s successfully.", name));
        } catch (Exception ex) {
            logger.error(String.format("Failed to save %s.", name), ex);
        }
    }
}
