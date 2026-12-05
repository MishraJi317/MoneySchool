package com.example.demo.dto.user.financial;

import com.example.demo.enums.InvestmentType;

import java.math.BigDecimal;

public record InvestmentRequest(

        InvestmentType type,
        String name,
        BigDecimal amount,
        BigDecimal currentValue

) {
}
