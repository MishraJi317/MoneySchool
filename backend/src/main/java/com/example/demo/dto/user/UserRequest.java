package com.example.demo.dto.user;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.util.List;

public record UserRequest(

    @NotBlank
    String name,

    @NotNull
    @Positive
    Integer age,

    String gender,

    String martialStatus,

    String city,

    List<String> preferredLanguage

) {}
