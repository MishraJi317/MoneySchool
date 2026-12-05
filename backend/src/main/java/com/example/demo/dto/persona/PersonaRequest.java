package com.example.demo.dto.persona;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

public record PersonaRequest(

        @NotNull
        @Positive
        Integer userId

) {
}
