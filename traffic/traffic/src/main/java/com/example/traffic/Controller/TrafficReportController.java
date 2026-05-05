package com.example.traffic.Controller;

import com.example.traffic.Entity.TrafficReport;
import com.example.traffic.Service.TrafficReportService;
import com.example.traffic.dto.ReportRequest;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/reports")
@CrossOrigin
public class TrafficReportController {
    private final TrafficReportService service;

    public TrafficReportController(TrafficReportService service) {
        this.service = service;
    }

    @PostMapping
    public TrafficReport add(@RequestBody ReportRequest req) {

        TrafficReport report = new TrafficReport();
        report.setUserId(req.getUserId());
        report.setLocation(req.getLocation());
        report.setReportType(req.getReportType());
        report.setSeverity(req.getSeverity());
        report.setCreatedAt(req.getCreatedAt());

        return service.addReport(report);
    }

    @GetMapping
    public List<TrafficReport> getAll() {
        return service.getAllReports();
    }

    @GetMapping("/location/{location}")
    public Object getByLocation(@PathVariable String location) {
        return service.getReportsByLocation(location);
    }

    @GetMapping("/severity/{level}")
    public Object getBySeverity(@PathVariable String level) {
        return service.getReportsBySeverity(level);
    }
}
