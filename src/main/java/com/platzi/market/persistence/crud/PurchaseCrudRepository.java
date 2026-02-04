package com.platzi.market.persistence.crud;

import com.platzi.market.persistence.entity.PurchaseEntity;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface PurchaseCrudRepository extends CrudRepository<PurchaseEntity, Long> {
    List<PurchaseEntity> findByIdCliente(Long idCliente);
}
