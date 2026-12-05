package com.example.demo.controller;

import com.example.demo.service.HealthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1/health")
public class HealthController {

    private final HealthService healthService;


    public HealthController(HealthService healthService) {
        this.healthService = healthService;
    }

    @GetMapping("/agent")
    public ResponseEntity<String> getAgentStatus(){
        String status = healthService.getAgentStatus();
        return ResponseEntity.ok(status);
    }
}
