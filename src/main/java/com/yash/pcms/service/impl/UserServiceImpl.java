package com.yash.pcms.service.impl;

import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.transaction.annotation.Transactional;

import com.yash.pcms.dao.UserDao;
import com.yash.pcms.model.User;
import com.yash.pcms.service.UserService;

/**
 * Implementation of {@link UserService} for managing user registration, authentication,
 * and lookup operations.
 * 
 * @author Ishwar G
 */
@Transactional
public class UserServiceImpl implements UserService {

    private static final Logger logger = LoggerFactory.getLogger(UserServiceImpl.class);

    private final UserDao userDao;
    private final BCryptPasswordEncoder passwordEncoder;

    /**
     * Constructs a UserServiceImpl with required DAO and password encoder.
     * 
     * @param userDao the DAO for user persistence
     * @param passwordEncoder the encoder for password hashing
     */
    public UserServiceImpl(UserDao userDao, BCryptPasswordEncoder passwordEncoder) {
        this.userDao = userDao;
        this.passwordEncoder = passwordEncoder;
    }

    /**
     * Registers a new user by encoding their password and assigning a default role if missing.
     * 
     * @param user the user to register
     * @return the registered user
     */
    @Override
    public User register(User user) {
        logger.info("Registering user with email: {}", user.getEmail());
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        if (user.getRole() == null) {
            user.setRole("USER");
            logger.debug("Default role 'USER' assigned to user: {}", user.getEmail());
        }
        return userDao.save(user);
    }

    /**
     * Authenticates a user using email and raw password.
     * 
     * @param email the user's email
     * @param rawPassword the raw password to verify
     * @return an Optional containing the authenticated user if credentials match
     */
    @Override
    public Optional<User> login(String email, String rawPassword) {
        logger.info("Attempting login for email: {}", email);
        Optional<User> opt = userDao.findByEmail(email);
        if (opt.isPresent()) {
            User u = opt.get();
            if (passwordEncoder.matches(rawPassword, u.getPassword())) {
                logger.debug("Login successful for user ID: {}", u.getId());
                return Optional.of(u);
            } else {
                logger.warn("Invalid password for email: {}", email);
            }
        } else {
            logger.warn("No user found with email: {}", email);
        }
        return Optional.empty();
    }

    /**
     * Finds a user by their email address.
     * 
     * @param email the user's email
     * @return an Optional containing the user if found
     */
    @Override
    public Optional<User> findByEmail(String email) {
        logger.debug("Finding user by email: {}", email);
        return userDao.findByEmail(email);
    }

    /**
     * Finds a user by their unique ID.
     * 
     * @param id the user's ID
     * @return an Optional containing the user if found
     */
    @Override
    public Optional<User> findById(Long id) {
        logger.debug("Finding user by ID: {}", id);
        return userDao.findById(id);
    }
}
