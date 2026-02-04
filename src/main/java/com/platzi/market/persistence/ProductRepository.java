package com.platzi.market.persistence;

import com.platzi.market.domain.dto.Category;
import com.platzi.market.domain.dto.Product;
import com.platzi.market.persistence.crud.ProductCrudRepository;
import com.platzi.market.persistence.entity.ProductEntity;
import com.platzi.market.persistence.mapper.ProductMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class ProductRepository implements com.platzi.market.domain.repository.ProductRepository {
    private final ProductCrudRepository productCrudRepository;
    private final ProductMapper productMapper;

    public ProductRepository(ProductCrudRepository productCrudRepository, ProductMapper productMapper) {
        this.productCrudRepository = productCrudRepository;
        this.productMapper = productMapper;
    }
    @Override
    public List<Product> getAll(){
        List<ProductEntity> productos = (List<ProductEntity>) productCrudRepository.findAll();
        return productMapper.toProducts(productos);
    }

    @Override
    public List<Product> getByCategory(Category category) {
        List<ProductEntity> productos = productCrudRepository.findByCategoriaOrderByNombreAsc(category);
        return productMapper.toProducts(productos);
    }

    @Override
    public List<Product> getScarseProducts(Long quantity) {
        List<ProductEntity> productos = productCrudRepository.findByCantidadStockLessThanAndEstado(quantity, true);
        return productMapper.toProducts(productos);
    }

    @Override
    public Optional<Product> getProduct(Long productId) {
        return productCrudRepository.findById(productId).map(productMapper::toProduct);
    }

    @Override
    public Product save(Product product) {
        ProductEntity producto = productMapper.toProduct(product);
        return productMapper.toProduct(productCrudRepository.save(producto));
    }

    @Override
    public void delete(Long idProducto){
        productCrudRepository.deleteById(idProducto);
    }
}
