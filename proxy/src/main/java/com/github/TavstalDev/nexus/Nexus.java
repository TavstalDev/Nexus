package com.github.TavstalDev.nexus;

import com.github.TavstalDev.nexus.config.reporting.Report;
import com.github.TavstalDev.nexus.events.*;
import com.github.TavstalDev.nexus.services.commands.CommandService;
import com.github.TavstalDev.nexus.services.commands.ICommandService;
import com.github.TavstalDev.nexus.services.config.ConfigService;
import com.github.TavstalDev.nexus.services.config.IConfigService;
import com.github.TavstalDev.nexus.services.customChat.CustomChatService;
import com.github.TavstalDev.nexus.services.customChat.ICustomChatService;
import com.github.TavstalDev.nexus.services.io.FileService;
import com.github.TavstalDev.nexus.services.io.IFileService;
import com.github.TavstalDev.nexus.services.logger.INexusLogger;
import com.github.TavstalDev.nexus.services.logger.NexusLogger;
import com.github.TavstalDev.nexus.services.prefix.FallbackPrefixService;
import com.github.TavstalDev.nexus.services.prefix.IPrefixService;
import com.github.TavstalDev.nexus.services.prefix.LuckPermsPrefixService;
import com.github.TavstalDev.nexus.services.reports.IPlayerReportService;
import com.github.TavstalDev.nexus.services.reports.PlayerReportService;
import com.github.TavstalDev.nexus.services.staff.IStaffService;
import com.github.TavstalDev.nexus.services.staff.StaffService;
import com.google.inject.Inject;
import com.velocitypowered.api.event.Subscribe;
import com.velocitypowered.api.event.proxy.ProxyInitializeEvent;
import com.velocitypowered.api.event.proxy.ProxyShutdownEvent;
import com.velocitypowered.api.plugin.Dependency;
import com.velocitypowered.api.plugin.Plugin;
import com.velocitypowered.api.plugin.PluginContainer;
import com.velocitypowered.api.plugin.annotation.DataDirectory;
import com.velocitypowered.api.proxy.ProxyServer;
import com.velocitypowered.api.scheduler.ScheduledTask;
import lombok.Getter;
import lombok.SneakyThrows;
import org.bstats.velocity.Metrics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.nio.file.Path;
import java.time.Duration;
import java.util.HashMap;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

/**
 * Main Velocity plugin entry point for Nexus.
 * Handles service initialization, command/event registration, and shutdown cleanup.
 */
@Plugin(
        id = "nexus",
        name = "nexusProxy",
        version = NexusConstants.VERSION,
        url = "https://tavstal.eu",
        authors = { "Tavstal" },
        dependencies = {
                @Dependency(id = "luckperms", optional = true)
        }
)
public class Nexus {
    public static Nexus instance;

    private final INexusLogger logger;

    @Getter
    private final ProxyServer proxy;

    @Getter
    private final Path dataFolder;

    private final Metrics.Factory metricsFactory;

    private final HashMap<Class<?>, Object> _serviceCollection = new HashMap<>();

    private ScheduledTask reportCleanerTask;

    @Inject
    public Nexus(ProxyServer proxy, @DataDirectory @NotNull Path dataFolder, Metrics.Factory metricsFactory) {
        instance = this;
        this.metricsFactory = metricsFactory;
        this.proxy = proxy;
        this.dataFolder = dataFolder;

        logger = new NexusLogger();
        _serviceCollection.put(INexusLogger.class, logger);
        IFileService fileService = new FileService(logger);
        _serviceCollection.put(IFileService.class, fileService);
        IConfigService configService = new ConfigService(logger, fileService);
        _serviceCollection.put(IConfigService.class, configService);
        _serviceCollection.put(IStaffService.class, new StaffService());
        _serviceCollection.put(ICustomChatService.class, new CustomChatService(configService));
        _serviceCollection.put(IPlayerReportService.class, new PlayerReportService(fileService));

        // Should be added at the end.
        _serviceCollection.put(ICommandService.class, new CommandService(logger, configService));
    }

    @SneakyThrows
    @Subscribe
    public void onProxyInitialization(ProxyInitializeEvent event) {
        IConfigService configService = getRequiredService(IConfigService.class);
        ICustomChatService chatService = getService(ICustomChatService.class);
        ICommandService commandService = getRequiredService(ICommandService.class);
        IStaffService staffService = getRequiredService(IStaffService.class);
        IPlayerReportService reportService = getRequiredService(IPlayerReportService.class);
        try {
            final long expirationTime = Duration.ofDays(1).toMillis();
            this.reportCleanerTask = this.proxy.getScheduler().buildTask(this, () -> {
                final long currentTime = System.currentTimeMillis();
                final Set<Report> expiredReports = reportService.get().stream().dropWhile(x ->
                        currentTime - x.getTimestamp() < expirationTime)
                        .collect(Collectors.toSet()
                        );
                for (var report : expiredReports)
                    reportService.remove(report);
                reportService.save();
            }).delay(1, TimeUnit.MINUTES).repeat(60, TimeUnit.MINUTES).schedule();


            Optional<PluginContainer> luckPermsContainer = proxy.getPluginManager().getPlugin("luckperms");
            if (luckPermsContainer.isPresent()) {
                logger.info("LuckPerms found! Attempting to hook into API.");
                _serviceCollection.put(IPrefixService.class, new LuckPermsPrefixService());
            } else {
                logger.warn("LuckPerms not found! Prefixes/suffixes will not be available.");
                _serviceCollection.put(IPrefixService.class, new FallbackPrefixService());
            }

            commandService.registerAll();

            //#region Register events

            new CommandEventListener(this, configService);
            new ChatEventListener(this, chatService);
            new PreConnectEventListener(this, configService, reportService, staffService);
            new ProxyPingEventListener(this, logger, configService, staffService);
            new ConnectEventListener(this, configService, staffService);
            new DisconnectEventListener(this, configService, staffService);
            proxy.getChannelRegistrar().register(NexusConstants.CHANNEL);

            //#endregion

            //#region Metrics
            try {
                metricsFactory.make(this, NexusConstants.BSTATS_ID);
            }
            catch (Exception ex)
            {
                logger.error("Failed to initialize metrics.", ex);
            }
            //#endregion
            logger.ok(String.format("nexusProxy v%s has been enabled!", NexusConstants.VERSION));
        }
        catch (Exception ex) {
            logger.error("An error occurred while enabling nexusProxy.", ex);
            commandService.unregisterAll();
        }
    }

    @SneakyThrows
    @Subscribe
    public void onProxyShutdown(ProxyShutdownEvent event) {
        try {
            ICommandService commandService = getRequiredService(ICommandService.class);

            if (this.reportCleanerTask != null)
                this.reportCleanerTask.cancel();
            commandService.unregisterAll();
            logger.ok(String.format("nexusProxy v%s has been disabled!", NexusConstants.VERSION));
        }
        finally {
            _serviceCollection.clear();
        }
    }

    public @Nullable <T> T getService(Class<T> clazz) {
        Object obj = _serviceCollection.get(clazz);
        if (obj == null)
            return null;
        return clazz.cast(obj);
    }

    public <T> T getRequiredService(Class<T> clazz) throws Exception {
        Object obj = _serviceCollection.get(clazz);
        if (obj == null)
            throw new Exception("Failed to get required service for: " + clazz.getName());

        return clazz.cast(obj);
    }
}