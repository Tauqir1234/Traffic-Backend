package com.example.traffic.Repository;

import com.example.traffic.Entity.Validation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ValidationRepository extends JpaRepository<Validation,Long> {
}
