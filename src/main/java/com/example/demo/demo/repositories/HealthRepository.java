package com.example.demo.demo.repositories;

import com.example.demo.demo.entities.HealthRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HealthRepository extends JpaRepository<HealthRecord, Long> {
}
