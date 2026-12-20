package com.github.TavstalDev.nexus.config;

import com.github.TavstalDev.nexus.config.reporting.Report;
import lombok.Getter;
import org.spongepowered.configurate.objectmapping.ConfigSerializable;

import java.util.LinkedHashSet;

@Getter
@SuppressWarnings("FieldMayBeFinal")
@ConfigSerializable
public class Reports {
    private LinkedHashSet<Report> reports = new LinkedHashSet<>();

    public Reports() {}

    public Reports(LinkedHashSet<Report> reports) {
        this.reports = reports;
    }
}
