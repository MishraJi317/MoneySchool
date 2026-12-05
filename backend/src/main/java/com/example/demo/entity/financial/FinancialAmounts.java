package com.example.demo.entity.financial;


import java.math.BigDecimal;
import java.math.RoundingMode;

final class FinancialAmounts {
    private FinancialAmounts() {}

    static BigDecimal optionalNonNegative(BigDecimal value, String field) {
        if (value == null) return null;
        if (value.signum() < 0) {
            throw new IllegalArgumentException(field + " cannot be negative");
        }
        BigDecimal normalized;
        try {
            normalized = value.setScale(2, RoundingMode.UNNECESSARY);
        } catch (ArithmeticException ex) {
            throw new IllegalArgumentException(field + " must have at most two decimal places");
        }
        if (normalized.precision() > 19) {
            throw new IllegalArgumentException(field + " exceeds supported precision");
        }
        return normalized;
    }

    static BigDecimal requiredNonNegative(BigDecimal value, String field) {
        if (value == null) throw new IllegalArgumentException(field + " is required");
        return optionalNonNegative(value, field);
    }

    static Integer optionalNonNegativeInteger(Integer value, String field) {
        if (value != null && value < 0) {
            throw new IllegalArgumentException(field + " cannot be negative");
        }
        return value;
    }
}
