package com.example.demo.dto.persona;

import jakarta.validation.constraints.*;
public record PersonaRequest(@NotNull @Positive Integer userId) {}
