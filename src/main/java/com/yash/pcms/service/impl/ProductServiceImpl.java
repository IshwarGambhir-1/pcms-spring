package com.yash.pcms.service.impl;

import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.transaction.annotation.Transactional;

import com.yash.pcms.dao.CatalogDao;
import com.yash.pcms.dao.ProductDao;
import com.yash.pcms.model.Product;
import com.yash.pcms.service.ProductService;

/**
 * Implementation of {@link ProductService} for managing product operations.
 * Handles creation, update, deletion, search, and count of products.
 * 
 * @author Ishwar G
 */
@Transactional
public class ProductServiceImpl implements ProductService {

    private static final Logger logger = LoggerFactory.getLogger(ProductServiceImpl.class);

    private final ProductDao productDao;
    private final CatalogDao catalogDao;

    /**
     * Constructs a ProductServiceImpl with required DAOs.
     * 
     * @param productDao the DAO for product persistence
     * @param catalogDao the DAO for catalog lookup
     */
    public ProductServiceImpl(ProductDao productDao, CatalogDao catalogDao) {
        this.productDao = productDao;
        this.catalogDao = catalogDao;
    }

    /**
     * Creates a new product entry.
     * 
     * @param product the product to create
     * @return the created product
     */
    @Override
    public Product create(Product product) {
        logger.info("Creating product: {}", product.getName());
        return productDao.save(product);
    }

    /**
     * Updates an existing product.
     * 
     * @param product the product with updated details
     * @return the updated product
     */
    @Override
    public Product update(Product product) {
        logger.info("Updating product ID: {}", product.getId());
        return productDao.update(product);
    }

    /**
     * Deletes a product by its ID.
     * 
     * @param id the ID of the product to delete
     */
    @Override
    public void delete(Long id) {
        logger.info("Deleting product ID: {}", id);
        Optional<Product> p = productDao.findById(id);
        p.ifPresent(product -> productDao.delete(product));
    }

    /**
     * Finds a product by its ID.
     * 
     * @param id the product ID
     * @return an Optional containing the product if found
     */
    @Override
    public Optional<Product> findById(Long id) {
        logger.debug("Finding product by ID: {}", id);
        return productDao.findById(id);
    }

    /**
     * Retrieves a paginated list of products matching the search criteria.
     * 
     * @param page the page number
     * @param size the number of items per page
     * @param search the search keyword (optional)
     * @return list of matching products
     */
    @Override
    public List<Product> list(int page, int size, String search) {
        logger.debug("Listing products - page: {}, size: {}, search: {}", page, size, search);
        return productDao.findAll(page, size, search);
    }

    /**
     * Counts the total number of products matching the search criteria.
     * 
     * @param search the search keyword (optional)
     * @return total count of matching products
     */
    @Override
    public long count(String search) {
        logger.debug("Counting products with search: {}", search);
        return productDao.count(search);
    }
}
