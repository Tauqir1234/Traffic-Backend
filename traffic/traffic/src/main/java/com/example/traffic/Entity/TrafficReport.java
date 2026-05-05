package com.example.traffic.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "trafficreports")
@NoArgsConstructor
@AllArgsConstructor
public class TrafficReport {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long reportId;

    private Long userId;
    private String location;
    private String reportType;
    private String severity;

    private LocalDateTime createdAt;
}
