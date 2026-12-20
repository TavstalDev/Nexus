package com.github.TavstalDev.nexus.services.logger;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * Logger abstraction used by Nexus services.
 */
public interface INexusLogger {

    /** Creates a child logger with a module name. */
    INexusLogger withModule(String module);

    /** Creates a child logger using the class simple name as module name. */
    INexusLogger withModule(@NotNull Class<?> module);

    /** Logs an info message. */
    void info(@NotNull String text, @Nullable Exception ex);
    /** Logs an info message. */
    void info(@NotNull String text);

    /** Logs a success/ok message. */
    void ok(@NotNull String text, @Nullable Exception ex);
    /** Logs a success/ok message. */
    void ok(@NotNull String text);

    /** Logs a warning message. */
    void warn(@NotNull String text, @Nullable Exception ex);
    /** Logs a warning message. */
    void warn(@NotNull String text);

    /** Logs an error message. */
    void error(@NotNull String text, @Nullable Exception ex);
    /** Logs an error message. */
    void error(@NotNull String text);

    /** Logs a debug message. */
    void debug(@NotNull String text, @Nullable Exception ex);
    /** Logs a debug message. */
    void debug(@NotNull String text);
}
