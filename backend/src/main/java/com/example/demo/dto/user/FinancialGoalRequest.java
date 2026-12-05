package com.example.demo.dto.user;

import com.example.demo.enums.GoalType;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;
public record FinancialGoalRequest(
    @NotBlank @Size(max = 255) String title,
    @Size(max = 255) String description,
    @NotNull @Positive @Digits(integer = 17, fraction = 2) BigDecimal targetAmount,
    LocalDate targetDate,
    @NotNull GoalType goalType
) {}
