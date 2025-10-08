package com.yash.pcms.dao;

import com.yash.pcms.model.Product;
import java.util.List;
import java.util.Optional;

public interface ProductDao {
    Product save(Product product);
    Product update(Product product);
    void delete(Product product);
    Optional<Product> findById(Long id);
    List<Product> findAll(int page, int size, String search);
    long count(String search);
}
