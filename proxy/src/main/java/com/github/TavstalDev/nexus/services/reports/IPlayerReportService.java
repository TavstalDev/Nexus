package com.github.TavstalDev.nexus.services.reports;

import com.github.TavstalDev.nexus.config.reporting.Report;

import java.util.Set;

/**
 * Stores and manages player reports.
 */
public interface IPlayerReportService {
    /** @return a copy of active reports */
    Set<Report> get();

    /** Adds a report. */
    void add(Report report);

    /** Removes a report. */
    void remove(Report report);

    /** Persists reports to disk. */
    void save();
}
