package com.example.demo.dto.user.financial;

import com.example.demo.enums.LoanType;

import java.math.BigDecimal;

public record LoansRequest(

        LoanType type,
        BigDecimal principalAmount,
        BigDecimal outstandingAmount,
        BigDecimal annualInterest,
        BigDecimal monthlyEmi,
        Integer remainingTenureMonths

) {
}
