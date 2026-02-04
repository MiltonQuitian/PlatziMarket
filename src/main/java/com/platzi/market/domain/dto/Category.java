package com.platzi.market.domain.dto;


public record Category(
        Long categoryId,
        String category,
        boolean active
) {
}
