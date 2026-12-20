package com.github.TavstalDev.nexus.command.staff;

import com.github.TavstalDev.nexus.Nexus;
import com.github.TavstalDev.nexus.command.CommandBase;
import com.github.TavstalDev.nexus.services.prefix.IPrefixService;
import com.github.TavstalDev.nexus.services.staff.IStaffService;
import com.github.TavstalDev.nexus.util.MessageUtils;
import lombok.SneakyThrows;

import java.util.Map;

/** {@inheritDoc} */
public final class StaffListCommand extends CommandBase {
    private final IStaffService staffService;
    private final IPrefixService prefixService;

    /**
     * Constructs a StaffListCommand instance with predefined command details.
     */
    @SneakyThrows
    public StaffListCommand() {
        super("stafflist",
                "",
                "Shows the list of online staffs.",
                "nexus.command.stafflist",
                new String[]{"sl", "onlinestaff", "onlinestaffs"}
        );
        this.staffService = Nexus.instance.getRequiredService(IStaffService.class);
        this.prefixService = Nexus.instance.getRequiredService(IPrefixService.class);
    }

    /** {@inheritDoc} */
    @Override
    public void execute(final Invocation invocation) {
        var source = invocation.source();

        // Check if the source has the required permission.
        if (!source.hasPermission(this.permission)) {
            MessageUtils.sendRichMsg(source, messages.getGeneral().getNoPermission());
            return;
        }

        // Retrieve the header, footer, and list of online staff members.
        var header = messages.getStaff().getListHeader();
        var footer = messages.getStaff().getListFooter();
        var staffs = staffService.getOnlineStaff();

        // Handle the case where no staff members are online.
        if (staffs.isEmpty()) {
            MessageUtils.sendRichMsg(source, header);
            MessageUtils.sendRichMsg(source, messages.getStaff().getListNoStaff());
            MessageUtils.sendRichMsg(source, footer);
            return;
        }

        // Send the header message.
        MessageUtils.sendRichMsg(source, header);

        // Format and send the list of online staff members.
        var staffEntry = messages.getStaff().getListFormat();
        for (var staff : staffs) {
            MessageUtils.sendRichMsg(source, staffEntry, Map.of(
                    "player", staff.getUsername(),
                    "server", staff.getCurrentServer().isPresent() ? staff.getCurrentServer().get().getServerInfo().getName() : "?????",
                    "prefix", prefixService.getPrefix(staff),
                    "suffix", prefixService.getSuffix(staff)
            ));
        }

        // Send the footer message.
        MessageUtils.sendRichMsg(source, footer);
    }
}