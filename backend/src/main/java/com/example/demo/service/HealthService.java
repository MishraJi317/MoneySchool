package com.example.demo.service;


import com.example.demo.dto.health.HealthResponse;
public interface HealthService {
    HealthResponse getAgentStatus();
}
