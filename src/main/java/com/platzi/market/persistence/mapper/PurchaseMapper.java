package com.platzi.market.persistence.mapper;

import com.platzi.market.domain.dto.Purchase;
import com.platzi.market.persistence.entity.PurchaseEntity;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

import java.util.List;

@Mapper(componentModel = "spring", uses = {PurchaseItemMapper.class})
public interface PurchaseMapper {
    @Mapping(source = "id", target = "purchaseId")
    @Mapping(source = "idCliente", target = "clientId")
    @Mapping(source = "idMedioPago", target = "methodPayId")
    @Mapping(source = "detalleVentas", target = "itemList")
    @Mapping(source = "comentario", target = "comment")
    Purchase toPurchase(PurchaseEntity purchaseEntity);
    List<Purchase> toPurchases(List<PurchaseEntity> compras);

    @InheritInverseConfiguration
    @Mapping(target = "cliente", ignore = true)
    @Mapping(target = "fecha", ignore = true)
    @Mapping(target = "medioPago", ignore = true)
    @Mapping(target = "estado", ignore = true)
    PurchaseEntity toPurchase(Purchase purchase);
}
