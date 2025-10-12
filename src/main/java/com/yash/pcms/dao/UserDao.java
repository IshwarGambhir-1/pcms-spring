package com.yash.pcms.dao;

import com.yash.pcms.model.User;
import java.util.Optional;

/**
 * Data Access Object interface for User entity.
 * Provides methods for CRUD operations and user lookup.
 * 
 * @author Ishwar G
 */
public interface UserDao {

    /**
     * Saves a new User entity.
     * 
     * @param user the User to save
     * @return the saved User
     */
    User save(User user);

    /**
     * Updates an existing User entity.
     * 
     * @param user the User to update
     * @return the updated User
     */
    User update(User user);

    /**
     * Deletes a User entity.
     * 
     * @param user the User to delete
     */
    void delete(User user);

    /**
     * Finds a User by its ID.
     * 
     * @param id the User ID
     * @return Optional containing the User if found
     */
    Optional<User> findById(Long id);

    /**
     * Finds a User by their email address.
     * 
     * @param email the User's email
     * @return Optional containing the User if found
     */
    Optional<User> findByEmail(String email);
}
