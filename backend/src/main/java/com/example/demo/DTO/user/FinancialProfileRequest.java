package com.example.demo.dto.user;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record FinancialProfileRequest(

        @NotNull
        @PositiveOrZero
        BigDecimal monthlyIncome,

        @NotNull
        @PositiveOrZero
        BigDecimal monthlyExpenses,

        @PositiveOrZero
        BigDecimal currentSavings,

        String investments,
        String loans,

        Boolean insurance,

        String emergencyFunds,

        String assets,

        String liabilities



) {
}
