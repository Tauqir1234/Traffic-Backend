package com.example.traffic.Service;

import com.example.traffic.Entity.TrafficReport;
import com.example.traffic.Repository.TrafficReportRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class TrafficReportService {
    private final TrafficReportRepository repo;

    public TrafficReportService(TrafficReportRepository repo) {
        this.repo = repo;
    }

    public TrafficReport addReport(TrafficReport report) {

        if (report.getLocation() == null || report.getReportType() == null) {
            throw new RuntimeException("Invalid report data");
        }
        if (report.getCreatedAt() == null) {
            report.setCreatedAt(LocalDateTime.now());
        }

        return repo.save(report);
    }

    public List<TrafficReport> getAllReports() {
        return repo.findAll();
    }

    public List<TrafficReport> getReportsByLocation(String location) {
        return repo.findAll()
                .stream()
                .filter(r -> r.getLocation().equalsIgnoreCase(location))
                .toList();
    }

    public List<TrafficReport> getReportsBySeverity(String severity) {
        return repo.findAll()
                .stream()
                .filter(r -> r.getSeverity().equalsIgnoreCase(severity))
                .toList();
    }
}
