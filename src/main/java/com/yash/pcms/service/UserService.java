package com.yash.pcms.service;

import com.yash.pcms.model.User;
import java.util.Optional;

/**
 * Service interface for managing user operations such as registration, login, and lookup.
 * Provides methods for authentication and user retrieval.
 * 
 * @author Ishwar G
 */
public interface UserService {

    /**
     * Registers a new user in the system.
     * 
     * @param user the user to register
     * @return the registered user
     */
    User register(User user);

    /**
     * Authenticates a user using email and raw password.
     * 
     * @param email the user's email
     * @param rawPassword the user's raw (unencrypted) password
     * @return an Optional containing the authenticated user if credentials are valid
     */
    Optional<User> login(String email, String rawPassword);

    /**
     * Finds a user by their email address.
     * 
     * @param email the user's email
     * @return an Optional containing the user if found
     */
    Optional<User> findByEmail(String email);

    /**
     * Finds a user by their unique ID.
     * 
     * @param id the user's ID
     * @return an Optional containing the user if found
     */
    Optional<User> findById(Long id);
}
