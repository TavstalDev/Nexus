package com.github.TavstalDev.nexus.events;

import com.github.TavstalDev.nexus.Nexus;
import com.github.TavstalDev.nexus.services.config.IConfigService;
import com.velocitypowered.api.command.CommandSource;
import com.velocitypowered.api.event.AwaitingEventExecutor;
import com.velocitypowered.api.event.EventTask;
import com.velocitypowered.api.event.command.CommandExecuteEvent;
import com.velocitypowered.api.proxy.Player;
import net.kyori.adventure.text.Component;
import org.jetbrains.annotations.Nullable;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;

/**
 * Limits command execution rate to mitigate crash attempts.
 */
public class CommandEventListener implements AwaitingEventExecutor<CommandExecuteEvent> {
    private final IConfigService configService;
    private final Map<UUID, Integer> executions = new ConcurrentHashMap<>();

    /**
     * Registers the command listener.
     */
    public CommandEventListener(Nexus plugin, IConfigService configService) {
        this.configService = configService;
        plugin.getProxy().getEventManager().register(plugin, CommandExecuteEvent.class, this);
    }

    public @Nullable EventTask executeAsync(CommandExecuteEvent event) {
        return EventTask.async(() -> {
            CommandSource source = event.getCommandSource();
            if (!(source instanceof Player player)) {
                return;
            }
            var antiCrasher = configService.getSettings().getAntiCrashHandler();
            if (!antiCrasher.isEnabled()) {
                return;
            }
            UUID uuid = player.getUniqueId();
            int count = executions.getOrDefault(uuid, 0) + 1;
            if (count >= 10) {
                executions.remove(uuid);
                player.disconnect(Component.text(antiCrasher.getMessage()));
                return;
            }

            if (!executions.containsKey(uuid)) {
                Nexus.instance.getProxy().getScheduler().buildTask(Nexus.instance, () ->
                        executions.remove(uuid)).delay(antiCrasher.getClearTime(), TimeUnit.MILLISECONDS
                ).schedule();
            }
            executions.put(uuid, count);
        });
    }
}