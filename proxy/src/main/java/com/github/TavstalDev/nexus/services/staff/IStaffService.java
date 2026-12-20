package com.github.TavstalDev.nexus.services.staff;

import com.velocitypowered.api.proxy.Player;

import java.util.Set;
import java.util.UUID;

/**
 * Tracks online staff members.
 */
public interface IStaffService {
    /** Marks a player UUID as staff-online. */
    void add(UUID uuid);

    /** Removes a player UUID from staff-online tracking. */
    void remove(UUID uuid);

    /** @return currently online staff players */
    Set<Player> getOnlineStaff();
}
