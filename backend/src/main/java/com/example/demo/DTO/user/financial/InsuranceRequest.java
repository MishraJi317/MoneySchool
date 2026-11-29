package com.example.demo.dto.user.financial;

import com.example.demo.enums.InsuranceType;

import java.math.BigDecimal;

public record InsuranceRequest(
        InsuranceType type,
        BigDecimal coverageAmount,
        BigDecimal annualPremium
) {
}
