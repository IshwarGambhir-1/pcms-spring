package com.yash.pcms.dao;

import com.yash.pcms.model.Cart;
import com.yash.pcms.model.User;
import java.util.Optional;

/**
 * Data Access Object interface for Cart entity.
 * Provides methods for CRUD operations and user-based retrieval.
 * 
 * @author Ishwar G
 */
public interface CartDao {

    /**
     * Saves a new Cart entity.
     * 
     * @param cart the Cart to save
     * @return the saved Cart
     */
    Cart save(Cart cart);

    /**
     * Updates an existing Cart entity.
     * 
     * @param cart the Cart to update
     * @return the updated Cart
     */
    Cart update(Cart cart);

    /**
     * Deletes a Cart entity.
     * 
     * @param cart the Cart to delete
     */
    void delete(Cart cart);

    /**
     * Finds a Cart by its ID.
     * 
     * @param id the Cart ID
     * @return Optional containing the Cart if found
     */
    Optional<Cart> findById(Long id);

    /**
     * Finds a Cart associated with a specific User.
     * 
     * @param user the User whose Cart is to be retrieved
     * @return Optional containing the Cart if found
     */
    Optional<Cart> findByUser(User user);
}
