package com.platzi.market.persistence.mapper;

import com.platzi.market.domain.dto.Purchase;
import com.platzi.market.domain.dto.PurchaseItem;
import com.platzi.market.persistence.entity.DetailSaleEntity;
import com.platzi.market.persistence.entity.PurchaseEntity;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

@Mapper(componentModel = "spring", uses = {ProductMapper.class})
public interface PurchaseItemMapper {
    @Mapping(source = "id.idProducto", target = "productId")
    @Mapping(source = "cantidad", target = "quantity")
    @Mapping(source = "estado", target = "active")
    PurchaseItem toPurchaseItem(DetailSaleEntity detailSaleEntity);

    @InheritInverseConfiguration
    @Mapping(target = "compra", ignore = true)
    @Mapping(target = "producto", ignore = true)
    @Mapping(target = "id.idCompra", ignore = true)
    DetailSaleEntity toDetailSale(PurchaseItem purchaseItem);
}
