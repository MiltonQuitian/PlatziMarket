package com.platzi.market.domain.service;

import com.platzi.market.domain.dto.Purchase;
import com.platzi.market.domain.repository.PurchaseRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PurchaseService {
    private final PurchaseRepository purchaseRepository;

    public PurchaseService(PurchaseRepository purchaseRepository) {
        this.purchaseRepository = purchaseRepository;
    }

    public Optional<Purchase> getById(Long purchaseId){
        return Optional.ofNullable(purchaseRepository.getById(purchaseId));
    }

    public List<Purchase> getByClient(Long clientId){
        return purchaseRepository.getByClient(clientId);
    }

    public Purchase save(Purchase purchase){
        return purchaseRepository.save(purchase);
    }

    public boolean delete(Long purchaseId){
        return getById(purchaseId)
                .map(purchase -> {
                    purchaseRepository.delete(purchaseId);
                    return true;
                }).orElse(false);
    }
}
