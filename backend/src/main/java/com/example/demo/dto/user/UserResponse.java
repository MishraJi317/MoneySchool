package com.example.demo.dto.user;

import java.util.List;

public record UserResponse(
        Integer id,
        String name,
        Integer age,
        String gender,
        String martialStatus,
        String city,
        List<String> perferredLanguage


) {
}
