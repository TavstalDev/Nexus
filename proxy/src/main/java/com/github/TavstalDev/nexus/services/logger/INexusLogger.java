package com.github.TavstalDev.nexus.services.logger;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface INexusLogger {

    INexusLogger withModule(String module);

    INexusLogger withModule(@NotNull Class<?> module);

    void info(@NotNull String text, @Nullable Exception ex);

    void info(@NotNull String text);

    void ok(@NotNull String text, @Nullable Exception ex);

    void ok(@NotNull String text);

    void warn(@NotNull String text, @Nullable Exception ex);

    void warn(@NotNull String text);

    void error(@NotNull String text, @Nullable Exception ex);

    void error(@NotNull String text);

    void debug(@NotNull String text, @Nullable Exception ex);

    void debug(@NotNull String text);
}
