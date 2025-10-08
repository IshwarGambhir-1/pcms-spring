package com.yash.pcms.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.transaction.annotation.Transactional;

import com.yash.pcms.dao.CatalogDao;
import com.yash.pcms.dao.ProductDao;
import com.yash.pcms.model.Product;
import com.yash.pcms.service.ProductService;

@Transactional
public class ProductServiceImpl implements ProductService {

    private final ProductDao productDao;
    private final CatalogDao catalogDao;

    public ProductServiceImpl(ProductDao productDao, CatalogDao catalogDao) {
        this.productDao= productDao;
        this.catalogDao= catalogDao;
    }

    @Override
    public Product create(Product product) {
        return productDao.save(product);
    }

    @Override
    public Product update(Product product) {
        return productDao.update(product);
    }

    @Override
    public void delete(Long id) {
        Optional<Product> p = productDao.findById(id);
        p.ifPresent(product -> productDao.delete(product));
    }

    @Override
    public Optional<Product> findById(Long id) {
        return productDao.findById(id);
    }

    @Override
    public List<Product> list(int page, int size, String search) {
        return productDao.findAll(page, size, search);
    }

    @Override
    public long count(String search) {
        return productDao.count(search);
    }
}
