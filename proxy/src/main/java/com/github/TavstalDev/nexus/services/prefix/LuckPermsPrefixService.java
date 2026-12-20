package com.github.TavstalDev.nexus.services.prefix;

import com.velocitypowered.api.proxy.Player;
import net.luckperms.api.LuckPerms;
import net.luckperms.api.LuckPermsProvider;
import net.luckperms.api.model.group.Group;
import net.luckperms.api.model.user.User;
import org.jetbrains.annotations.Nullable;

/** {@inheritDoc} */
public class LuckPermsPrefixService implements IPrefixService {
    private final LuckPerms luckPerms;

    /**
     * Constructs a LuckPrefix instance with the specified LuckPerms instance.
     *
     * @param luckPerms The LuckPerms instance used to retrieve user and group data.
     */
    public LuckPermsPrefixService() {
        this.luckPerms = LuckPermsProvider.get();
    }

    /** {@inheritDoc} */
    @Override
    public String getPrefix(Player player) {
        var group = getGroup(player);
        if (group == null)
            return "";
        var meta = group.getCachedData().getMetaData();
        return meta.getPrefix() != null ? meta.getPrefix() : "";
    }

    /** {@inheritDoc} */
    @Override
    public String getSuffix(Player player) {
        var group = getGroup(player);
        if (group == null)
            return "";
        var meta = group.getCachedData().getMetaData();
        return meta.getSuffix() != null ? meta.getSuffix() : "";
    }

    private @Nullable Group getGroup(Player player) {
        User user = luckPerms.getUserManager().getUser(player.getUniqueId());
        if (user == null)
            return null;
        return luckPerms.getGroupManager().getGroup(user.getPrimaryGroup());
    }
}