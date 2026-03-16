package com.example.demo.demo.controllers;

import com.example.demo.demo.services.HealtServices;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthController {

    private final HealtServices healtServices;

    public HealthController(HealtServices healtServices) {
        this.healtServices = healtServices;
    }

    @GetMapping("/health")
    public String health() {
        return healtServices.health();
    }

    @GetMapping("/health/history")
    public java.util.List<com.example.demo.demo.entities.HealthRecord> history() {
        return healtServices.getAllRecords();
    }
}
