package com.github.TavstalDev.nexus.services.reports;

import com.github.TavstalDev.nexus.Nexus;
import com.github.TavstalDev.nexus.config.Reports;
import com.github.TavstalDev.nexus.config.reporting.Report;
import com.github.TavstalDev.nexus.services.io.IFileService;

import java.nio.file.Path;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

/** {@inheritDoc} */
public class PlayerReportService implements IPlayerReportService {
    private final IFileService fileService;
    private final Path path;
    private final LinkedHashSet<Report> reports;

    public PlayerReportService(IFileService fileService) {
        this.fileService = fileService;
        var dataPath = Nexus.instance.getDataFolder();
        path = dataPath.resolve("reports.json");
        var local = fileService.loadJson(path, new Reports());
        assert local != null;
        reports = local.getReports();
    }

    /** {@inheritDoc} */
    @Override
    public Set<Report> get() {
        return new HashSet<>(reports); // prevents reports to be modified
    }

    /** {@inheritDoc} */
    @Override
    public void add(Report report) {
        reports.add(report);
    }

    /** {@inheritDoc} */
    @Override
    public void remove(Report report) {
        reports.remove(report);
    }

    @Override
    public void save() {
        fileService.saveJson(path, new Reports(reports));
    }
}
