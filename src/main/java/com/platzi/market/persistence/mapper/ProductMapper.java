package com.platzi.market.persistence.mapper;

import com.platzi.market.domain.dto.Product;
import com.platzi.market.persistence.entity.ProductEntity;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

import java.util.List;

@Mapper(componentModel = "spring", uses = {CategoryMapper.class})
public interface ProductMapper {
    @Mapping(source = "id", target = "productId")
    @Mapping(source = "idCategoria", target = "categoryId")
    @Mapping(source = "nombre", target = "name")
    @Mapping(source = "precioVenta", target = "price")
    @Mapping(source = "cantidadStock", target = "stock")
    @Mapping(source = "estado", target = "active")
    @Mapping(source = "categoria", target = "category")
    Product toProduct(ProductEntity producto);

    List<Product> toProducts(List<ProductEntity> products);

    @InheritInverseConfiguration
    @Mapping(target = "codigoBarras", ignore = true)
    ProductEntity toProduct(Product product);

}
