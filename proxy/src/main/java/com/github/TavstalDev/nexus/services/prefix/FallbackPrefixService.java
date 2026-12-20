package com.github.TavstalDev.nexus.services.prefix;

import com.velocitypowered.api.proxy.Player;

/** {@inheritDoc} */
public class FallbackPrefixService implements IPrefixService {

    /** {@inheritDoc} */
    @Override
    public String getPrefix(Player player) {
        return "";
    }

    /** {@inheritDoc} */
    @Override
    public String getSuffix(Player player) {
        return "";
    }
}
