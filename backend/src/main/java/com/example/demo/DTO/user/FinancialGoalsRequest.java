package com.example.demo.dto.user;

public record FinancialGoalsRequest(
        String shortTermsGoals,
        String longTermGoals,
        String investmentExperience

) {
}
