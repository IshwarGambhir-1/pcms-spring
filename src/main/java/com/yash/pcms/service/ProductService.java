package com.yash.pcms.service;

import com.yash.pcms.model.Product;
import java.util.List;
import java.util.Optional;

public interface ProductService {
    Product create(Product product);
    Product update(Product product);
    void delete(Long id);
    Optional<Product> findById(Long id);
    List<Product> list(int page, int size, String search);
    long count(String search);
}
