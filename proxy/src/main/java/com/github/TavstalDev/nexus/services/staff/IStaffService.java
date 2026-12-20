package com.github.TavstalDev.nexus.services.staff;

import com.velocitypowered.api.proxy.Player;

import java.util.Set;
import java.util.UUID;

public interface IStaffService {
    void add(UUID uuid);

    void remove(UUID uuid);

    Set<Player> getOnlineStaff();
}
