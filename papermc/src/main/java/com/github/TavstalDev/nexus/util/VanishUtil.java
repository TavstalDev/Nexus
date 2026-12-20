package com.github.TavstalDev.nexus.util;

import org.bukkit.entity.Player;
import org.bukkit.metadata.MetadataValue;

import java.util.Optional;

/**
 * Utility methods for checking player vanish state.
 */
public class VanishUtil {

    /**
     * Checks whether a player is vanished.
     *
     * @param player the player to check
     * @return {@code true} if the player is vanished
     */
    public static boolean isVanished(Player player) {
        Optional<MetadataValue> vanishedMeta = player.getMetadata("vanished").stream()
                .filter(MetadataValue::asBoolean)
                .findFirst();
        return vanishedMeta.isPresent();
    }
}
