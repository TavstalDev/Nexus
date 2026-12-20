package com.github.TavstalDev.nexus.services.prefix;

import com.velocitypowered.api.proxy.Player;

public interface IPrefixService {
    String getPrefix(Player player);

    String getSuffix(Player player);
}
