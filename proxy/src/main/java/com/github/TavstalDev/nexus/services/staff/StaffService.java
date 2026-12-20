package com.github.TavstalDev.nexus.services.staff;

import com.github.TavstalDev.nexus.Nexus;
import com.velocitypowered.api.proxy.Player;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

/** {@inheritDoc} */
public class StaffService implements IStaffService {
    private final Set<UUID> onlineStaff = new HashSet<>();

    /** {@inheritDoc} */
    @Override
    public void add(UUID uuid) {
        if (onlineStaff.contains(uuid))
            return;
        onlineStaff.add(uuid);
    }

    /** {@inheritDoc} */
    @Override
    public void remove(UUID uuid) {
        onlineStaff.removeIf(x -> x.equals(uuid));
    }

    /** {@inheritDoc} */
    @Override
    public Set<Player> getOnlineStaff() {
        Set<Player> staffPlayers = new HashSet<>();
        var proxy = Nexus.instance.getProxy();
        var staffCopy = new HashSet<>(onlineStaff);
        for (UUID uuid : staffCopy) {
            var player = proxy.getPlayer(uuid);
            if (player.isEmpty()) {
                onlineStaff.remove(uuid);
                continue;
            }
            staffPlayers.add(player.get());
        }
        return staffPlayers;
    }
}
