package com.example.demo.controller;


import com.example.demo.dto.health.HealthResponse;
import com.example.demo.enums.HealthStatus;
import com.example.demo.service.HealthService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/health")
public class HealthController {
    private final HealthService service;
    public HealthController(HealthService service) { this.service = service; }
    @GetMapping("/agent")
    public ResponseEntity<HealthResponse> getAgentStatus() {
        var response = service.getAgentStatus();
        return ResponseEntity.status(response.status() == HealthStatus.UP
                ? HttpStatus.OK : HttpStatus.SERVICE_UNAVAILABLE).body(response);
    }
}
