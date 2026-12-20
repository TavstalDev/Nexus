package com.github.TavstalDev.nexus.command.staff;

import com.github.TavstalDev.nexus.Nexus;
import com.github.TavstalDev.nexus.command.CommandBase;
import com.github.TavstalDev.nexus.services.reports.IPlayerReportService;
import com.github.TavstalDev.nexus.util.MessageUtils;
import lombok.SneakyThrows;

import java.util.ArrayList;
import java.util.Map;

/** {@inheritDoc} */
public class ReportListCommand extends CommandBase {
    private final IPlayerReportService playerReportService;

    @SneakyThrows
    public ReportListCommand() {
        super("reportlist",
                "",
                "Shows the list of active reports.",
                "nexus.command.reportlist",
                new String[]{"rl", "reports"}
        );
        this.playerReportService = Nexus.instance.getRequiredService(IPlayerReportService.class);
    }

    /** {@inheritDoc} */
    @Override
    public void execute(final Invocation invocation) {
        var source = invocation.source();
        int page = 1;

        // Parse the page number from the arguments, defaulting to 1 if not provided or invalid.
        if (invocation.arguments().length >= 1) {
            try {
                page = Integer.parseInt(invocation.arguments()[0]);
                if (page < 1)
                    page = 1;
            } catch (NumberFormatException e) {
                MessageUtils.sendRichMsg(source, messages.getGeneral().getInvalidNumber(), Map.of(
                        "number", invocation.arguments()[0]
                ));
                return;
            }
        }

        // Retrieve the list of active reports.
        var reports = new ArrayList<>(playerReportService.get());
        if (reports.isEmpty()) {
            MessageUtils.sendRichMsg(source, messages.getCommands().getPlayerReports().getEmpty());
            return;
        }

        // Calculate pagination details.
        int itemsPerPage = 10;
        int totalPages = (int) Math.ceil((double) reports.size() / itemsPerPage);
        if (page > totalPages)
            page = totalPages;

        // Send the header message.
        MessageUtils.sendRichMsg(source, messages.getCommands().getPlayerReports().getHeader());

        // Display the reports for the current page.
        for (int i = 0; i < itemsPerPage; i++) {
            int index = (page - 1) * itemsPerPage + i;
            if (index >= reports.size())
                break;
            var report = reports.get(index);
            MessageUtils.sendRichMsg(source, messages.getCommands().getPlayerReports().getFormat(), Map.of(
                    "player", report.getReporterName(),
                    "reason", report.getReason(),
                    "reported", report.getTargetName()
            ));
        }

        // Send the footer message with pagination details.
        MessageUtils.sendRichMsg(source, messages.getCommands().getPlayerReports().getFooter(), Map.of(
                "current", page,
                "max", totalPages
        ));
    }
}