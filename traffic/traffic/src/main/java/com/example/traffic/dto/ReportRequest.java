package com.example.traffic.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ReportRequest {
    private Long userId;
    private String location;
    private String reportType;
    private String severity;
    private LocalDateTime createdAt;
}
