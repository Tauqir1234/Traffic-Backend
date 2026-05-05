package com.example.traffic.Entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "validations")
public class Validation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long validationId;

    private Long reportId;
    private Long userId;
    private String voteType;
}
