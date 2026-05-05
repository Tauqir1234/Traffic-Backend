package com.example.traffic.dto;

import lombok.Data;

@Data
public class ValidationRequest {
    private Long reportId;
    private Long userId;
    private String voteType;
}
