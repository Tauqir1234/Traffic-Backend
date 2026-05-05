package com.example.traffic.Repository;

import com.example.traffic.Entity.TrafficReport;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TrafficReportRepository extends JpaRepository<TrafficReport,Long> {
}
