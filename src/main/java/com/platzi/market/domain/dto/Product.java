package com.platzi.market.domain.dto;

import java.math.BigDecimal;


public record Product (
        Long productId,
        Long categoryId,
        String name,
        BigDecimal price,
        Long stock,
        boolean active,
        Category category){
}
