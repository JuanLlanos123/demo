package com.example.demo.demo.services;

import com.example.demo.demo.entities.HealthRecord;
import com.example.demo.demo.repositories.HealthRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class HealtServices {
    private final HealthRepository healthRepository;

    public HealtServices(HealthRepository healthRepository) {
        this.healthRepository = healthRepository;
    }

    public String health() {
        HealthRecord record = new HealthRecord();
        record.setStatus("OK");
        record.setTimestamp(LocalDateTime.now().toString());
        healthRepository.save(record);
        return "OK en (recorded in DB)";
    }

    public List<HealthRecord> getAllRecords() {
        return healthRepository.findAll();
    }
}
