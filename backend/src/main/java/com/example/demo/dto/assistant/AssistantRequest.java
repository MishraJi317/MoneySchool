package com.example.demo.dto.assistant;

import jakarta.validation.constraints.*;

public record AssistantRequest(

        @NotNull
        @Positive
        Integer userId,

        @NotBlank
        @Size(max = 2000)
        String query

) {
}
