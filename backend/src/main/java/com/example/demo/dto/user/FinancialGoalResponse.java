package com.example.demo.dto.user;

import com.example.demo.enums.GoalType;
import com.example.demo.enums.GoalStatus;
import java.math.BigDecimal;
import java.time.LocalDate;
public record FinancialGoalResponse(Integer id, String title, String description,
    BigDecimal targetAmount, BigDecimal amountSaved, LocalDate targetDate,
    GoalType goalType, GoalStatus goalStatus, BigDecimal progressPercentage) {}
