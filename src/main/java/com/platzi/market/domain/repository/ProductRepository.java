package com.platzi.market.domain.repository;

import com.platzi.market.domain.dto.Category;
import com.platzi.market.domain.dto.Product;

import java.util.List;
import java.util.Optional;

public interface ProductRepository {
    List<Product> getAll();
    List<Product> getByCategory(Category category);
    List<Product> getScarseProducts(Long quantity);
    Optional<Product> getProduct(Long productId);
    Product save(Product product);
    void delete(Long productId);
}
