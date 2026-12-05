package com.example.demo.dto.health;

import com.example.demo.enums.HealthStatus;

public record HealthResponse(

        String service,
        HealthStatus status,
        Long responseTimeMs

) {
}
