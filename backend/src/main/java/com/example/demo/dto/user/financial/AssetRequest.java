package com.example.demo.dto.user.financial;

import com.example.demo.enums.AssetType;

import java.math.BigDecimal;

public record AssetRequest(

        AssetType type,
        String name,
        BigDecimal currentValue

) {
}
