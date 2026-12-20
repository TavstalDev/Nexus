package com.github.TavstalDev.nexus.services.logger;

import com.github.TavstalDev.nexus.util.LoggerUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.event.Level;

/** {@inheritDoc} */
public class NexusLogger implements INexusLogger {
    private final Logger _logger = LoggerFactory.getLogger("nexusProxy");
    private final String _module;

    public NexusLogger() {
        _module = null;
    }

    public NexusLogger(String module) {
        _module = module;
    }

    /** {@inheritDoc} */
    @Override
    public INexusLogger withModule(String module) {
        return new NexusLogger(module);
    }

    /** {@inheritDoc} */
    @Override
    public INexusLogger withModule(@NotNull Class<?> module) {
        return new NexusLogger(module.getSimpleName());
    }

    /** {@inheritDoc} */
    @Override
    public void info(@NotNull String text, @Nullable Exception ex) {
        logRich(Level.INFO, text, ex);
    }

    /** {@inheritDoc} */
    @Override
    public void info(@NotNull String text) {
        info(text, null);
    }

    /** {@inheritDoc} */
    @Override
    public void ok(@NotNull String text, @Nullable Exception ex) {
        logRich(Level.TRACE, text, ex);
    }

    /** {@inheritDoc} */
    @Override
    public void ok(@NotNull String text) {
        ok(text, null);
    }

    /** {@inheritDoc} */
    @Override
    public void warn(@NotNull String text, @Nullable Exception ex) {
        logRich(Level.WARN, text, ex);
    }

    /** {@inheritDoc} */
    @Override
    public void warn(@NotNull String text) {
        warn(text, null);
    }

    /** {@inheritDoc} */
    @Override
    public void error(@NotNull String text, @Nullable Exception ex) {
        logRich(Level.ERROR, text, ex);
    }

    /** {@inheritDoc} */
    @Override
    public void error(@NotNull String text) {
        error(text, null);
    }

    /** {@inheritDoc} */
    @Override
    public void debug(@NotNull String text, @Nullable Exception ex) {
        logRich(Level.DEBUG, text, ex);
    }

    /** {@inheritDoc} */
    @Override
    public void debug(@NotNull String text) {
        debug(text, null);
    }


    private void logRich(@NotNull Level level, @NotNull String text, @Nullable Exception ex) {
        String moduleText = "";
        if (_module != null)
            moduleText = String.format("[%s] ", _module);

        String color;
        switch (level.ordinal())
        {
            case 0:
            {
                color = LoggerUtils.ANSI_RED;
                break;
            }
            case 1:
            {
                color = LoggerUtils.ANSI_YELLOW;
                break;
            }
            case 2:
            {
                color = LoggerUtils.ANSI_CYAN;
                break;
            }
            case 3:
            {
                color = LoggerUtils.ANSI_PURPLE;
                break;
            }
            case 4:
            {
                color = LoggerUtils.ANSI_GREEN;
                break;
            }
            default: {
                color = "";
                break;
            }
        }

        _logger.atLevel(level).log(String.format("%s%s%s\u001B[0m", color, moduleText, text));
        if (ex != null)
            _logger.atLevel(level).log(String.format("%s└── Exception: %s: %s\u001B[0m", color, ex.getClass().getTypeName(), ex.getMessage()), ex);
    }
}