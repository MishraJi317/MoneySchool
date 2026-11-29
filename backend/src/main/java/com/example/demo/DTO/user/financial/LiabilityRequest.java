package com.example.demo.dto.user.financial;

import com.example.demo.enums.LiabilityType;

import java.math.BigDecimal;

public record LiabilityRequest(

        LiabilityType type,
        String description,
        BigDecimal outstandingAmount

) {
}
