package com.yash.pcms.dao;

import com.yash.pcms.model.Product;
import java.util.List;
import java.util.Optional;

/**
 * Data Access Object interface for Product entity.
 * Provides methods for CRUD operations and paginated search.
 * 
 * @author Ishwar G
 */
public interface ProductDao {

    /**
     * Saves a new Product entity.
     * 
     * @param product the Product to save
     * @return the saved Product
     */
    Product save(Product product);

    /**
     * Updates an existing Product entity.
     * 
     * @param product the Product to update
     * @return the updated Product
     */
    Product update(Product product);

    /**
     * Deletes a Product entity.
     * 
     * @param product the Product to delete
     */
    void delete(Product product);

    /**
     * Finds a Product by its ID.
     * 
     * @param id the Product ID
     * @return Optional containing the Product if found
     */
    Optional<Product> findById(Long id);

    /**
     * Retrieves a paginated list of Products matching the search criteria.
     * 
     * @param page the page number
     * @param size the number of items per page
     * @param search the search keyword (optional)
     * @return list of matching Products
     */
    List<Product> findAll(int page, int size, String search);

    /**
     * Counts the total number of Products matching the search criteria.
     * 
     * @param search the search keyword (optional)
     * @return total count of matching Products
     */
    long count(String search);
}
