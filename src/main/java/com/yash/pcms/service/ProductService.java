package com.yash.pcms.service;

import com.yash.pcms.model.Product;
import java.util.List;
import java.util.Optional;

/**
 * Service interface for managing product operations.
 * Provides methods to create, update, delete, search, and count products.
 * 
 * @author Ishwar G
 */
public interface ProductService {

    /**
     * Creates a new product entry.
     * 
     * @param product the product to create
     * @return the created product
     */
    Product create(Product product);

    /**
     * Updates an existing product.
     * 
     * @param product the product with updated details
     * @return the updated product
     */
    Product update(Product product);

    /**
     * Deletes a product by its ID.
     * 
     * @param id the ID of the product to delete
     */
    void delete(Long id);

    /**
     * Finds a product by its ID.
     * 
     * @param id the ID of the product
     * @return an Optional containing the product if found
     */
    Optional<Product> findById(Long id);

    /**
     * Retrieves a paginated list of products matching the search criteria.
     * 
     * @param page the page number to retrieve
     * @param size the number of products per page
     * @param search the search keyword (optional)
     * @return a list of matching products
     */
    List<Product> list(int page, int size, String search);

    /**
     * Counts the total number of products matching the search criteria.
     * 
     * @param search the search keyword (optional)
     * @return the count of matching products
     */
    long count(String search);
}
