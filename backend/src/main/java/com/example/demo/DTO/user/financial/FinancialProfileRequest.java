package com.example.demo.dto.user.financial;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.util.List;


public record FinancialProfileRequest(

        @NotNull
        @PositiveOrZero
        BigDecimal monthlyIncome,

        @NotNull
        @PositiveOrZero
        BigDecimal monthlyExpenses,

        @PositiveOrZero
        BigDecimal currentSavings,

        @PositiveOrZero
        BigDecimal emergencyFunds,

        @Valid
        List<InvestmentRequest> investments,

        @Valid
        List<LoansRequest> loans,

        @Valid
        List<InsuranceRequest> insurancePolicies,

        @Valid
        List<AssetRequest> assets,

        @Valid
        List<LiabilityRequest> liabilities



) {
}
