package com.platzi.market.domain.dto;

import java.math.BigDecimal;

public record PurchaseItem(
        Long productId,
        Integer quantity,
        BigDecimal total,
        Boolean active
) {
}
