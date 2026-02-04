package com.platzi.market.domain.repository;

import com.platzi.market.domain.dto.Purchase;

import java.util.List;

public interface PurchaseRepository {
    Purchase getById(Long purchaseId);
    List<Purchase> getByClient(Long clientId);
    Purchase save (Purchase purchase);
    void delete(Long purchaseId);
}
