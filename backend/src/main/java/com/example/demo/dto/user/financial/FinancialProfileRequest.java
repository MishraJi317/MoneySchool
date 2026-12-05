package com.example.demo.dto.user.financial;

import com.example.demo.enums.IncomeType;
import com.example.demo.enums.InvestmentExperience;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.util.List;

public record FinancialProfileRequest(
    @NotNull @PositiveOrZero @Digits(integer = 17, fraction = 2) BigDecimal monthlyIncome,
    @NotNull @PositiveOrZero @Digits(integer = 17, fraction = 2) BigDecimal monthlyExpenses,
    @PositiveOrZero @Digits(integer = 17, fraction = 2) BigDecimal currentSavings,
    @PositiveOrZero @Digits(integer = 17, fraction = 2) BigDecimal emergencyFunds,
    IncomeType incomeType,
    InvestmentExperience investmentExperience,
    List<@NotNull @Valid InvestmentRequest> investments,
    List<@NotNull @Valid LoansRequest> loans,
    List<@NotNull @Valid InsuranceRequest> insurancePolicies,
    List<@NotNull @Valid AssetRequest> assets,
    List<@NotNull @Valid LiabilityRequest> liabilities
) {}
