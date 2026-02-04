package com.platzi.market.domain.dto;

import java.util.List;

public record Purchase(
        Long purchaseId,
        Long clientId,
        Long methodPayId,
        List<PurchaseItem> itemList,
        String comment
) {
}
