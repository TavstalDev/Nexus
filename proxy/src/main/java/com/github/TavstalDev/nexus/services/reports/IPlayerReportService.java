package com.github.TavstalDev.nexus.services.reports;

import com.github.TavstalDev.nexus.config.reporting.Report;

import java.util.Set;

public interface IPlayerReportService {
    Set<Report> get();

    void add(Report report);

    void remove(Report report);

    void save();
}
