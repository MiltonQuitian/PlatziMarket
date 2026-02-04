package com.platzi.market.persistence.crud;

import com.platzi.market.domain.dto.Category;
import com.platzi.market.persistence.entity.ProductEntity;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface ProductCrudRepository extends CrudRepository<ProductEntity, Long> {
    //Consulta directa por SQL relacionada al método
    //@Query(value = "SELECT * FROM productos WHERE id_categoria=?", nativeQuery = true)
    List<ProductEntity> findByCategoriaOrderByNombreAsc(Category categoria);

    List<ProductEntity> findByCantidadStockLessThanAndEstado(Long cantidadStock, boolean estado);
}
