package com.github.TavstalDev.nexus.services.prefix;

import com.velocitypowered.api.proxy.Player;

/**
 * Provides chat prefix/suffix values for players.
 */
public interface IPrefixService {
    /**
     * @param player target player
     * @return prefix text (or empty string)
     */
    String getPrefix(Player player);

    /**
     * @param player target player
     * @return suffix text (or empty string)
     */
    String getSuffix(Player player);

}
