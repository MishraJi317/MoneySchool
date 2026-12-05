package com.example.demo.service.impl;


import com.example.demo.common.exception.ExternalApiException;
import com.example.demo.dto.health.HealthResponse;
import com.example.demo.enums.HealthStatus;
import com.example.demo.integration.ai.client.AiAgentClient;
import com.example.demo.service.HealthService;
import org.springframework.stereotype.Service;

@Service
public class HealthServiceImpl implements HealthService {
    private final AiAgentClient client;
    public HealthServiceImpl(AiAgentClient client) { this.client = client; }

    @Override
    public HealthResponse getAgentStatus() {
        long start = System.nanoTime();
        HealthStatus status;
        try {
            client.checkStatus();
            status = HealthStatus.UP;
        } catch (ExternalApiException ex) {
            status = HealthStatus.DOWN;
        }
        return new HealthResponse("AI Agent", status, (System.nanoTime() - start) / 1_000_000);
    }
}
