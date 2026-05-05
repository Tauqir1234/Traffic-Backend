package com.example.traffic.dto;

import lombok.Data;

@Data
public class RouteRequest {
    private Long userId;
    private String sourceAddress;
    private String destinationAddress;
    private String suggestion;
}
