package com.github.TavstalDev.nexus.config.messages;

import lombok.Getter;
import org.spongepowered.configurate.objectmapping.ConfigSerializable;

@Getter
@SuppressWarnings("FieldMayBeFinal")
@ConfigSerializable
public class StaffMessages {
    private String join = "<hover:show_text:'&cStaff Chat'>&c&l[S]</hover>&r &6%player% &7joined the game.";
    private String leave = "<hover:show_text:'&cStaff Chat'>&c&l[S]</hover>&r &6%player% &7left the game.";
    private String switchServer = "<hover:show_text:'&cStaff Chat'>&c&l[S]</hover>&r &6%player% &7switched server. &8(&e%from% &7-> &e%to%&8)";
    private String listHeader = "&8&m                               ";
    private String listFormat = "%prefix% &e%player% %suffix%&7- &6%server%";
    private String listFooter = "&8&m                               ";
    private String listNoStaff = "&7There are no staff members online.";
}
