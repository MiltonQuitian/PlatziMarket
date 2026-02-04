package com.platzi.market.persistence;

import com.platzi.market.domain.dto.Purchase;
import com.platzi.market.persistence.crud.PurchaseCrudRepository;
import com.platzi.market.persistence.entity.PurchaseEntity;
import com.platzi.market.persistence.mapper.PurchaseMapper;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public class PurchaseRepository implements com.platzi.market.domain.repository.PurchaseRepository {

    private final PurchaseCrudRepository purchaseCrudRepository;
    private final PurchaseMapper purchaseMapper;

    public PurchaseRepository(PurchaseCrudRepository purchaseCrudRepository, PurchaseMapper purchaseMapper) {
        this.purchaseCrudRepository = purchaseCrudRepository;
        this.purchaseMapper = purchaseMapper;
    }

    @Override
    public Purchase getById(Long purchaseId) {
        return purchaseCrudRepository.findById(purchaseId)
                .map(purchaseMapper::toPurchase)
                .orElse(null);
    }

    @Override
    public List<Purchase> getByClient(Long clientId) {
        return purchaseMapper.toPurchases(purchaseCrudRepository.findByIdCliente(clientId));
    }

    @Override
    public Purchase save(Purchase purchase) {
        PurchaseEntity compra = purchaseMapper.toPurchase(purchase);
        compra.setEstado(true);
        compra.setFecha(LocalDateTime.now());
        compra.getDetalleVentas().forEach(product -> product.setCompra(compra));
        return purchaseMapper.toPurchase(purchaseCrudRepository.save(compra));
    }

    @Override
    public void delete(Long purchaseId) {
        this.purchaseCrudRepository.deleteById(purchaseId);
    }
}
