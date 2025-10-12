package com.yash.pcms.dao.impl;

import java.util.Optional;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.yash.pcms.dao.UserDao;
import com.yash.pcms.model.User;

/**
 * Implementation of UserDao using Hibernate for persistence operations.
 * Handles CRUD operations and user lookup by ID or email.
 * 
 * @author Ishwar G
 */
public class UserDaoImpl implements UserDao {

    private static final Logger logger = LoggerFactory.getLogger(UserDaoImpl.class);

    private final SessionFactory sessionFactory;

    /**
     * Constructor for injecting SessionFactory.
     * 
     * @param sessionFactory the Hibernate SessionFactory
     */
    public UserDaoImpl(SessionFactory sessionFactory) {
        this.sessionFactory= sessionFactory;
    }

    /**
     * Saves a new User entity to the database.
     * 
     * @param user the User to save
     * @return the saved User
     */
    @Override
    public User save(User user) {
        logger.info("Saving user with email: {}", user.getEmail());
        Session s = sessionFactory.getCurrentSession();
        s.save(user);
        return user;
    }

    /**
     * Updates an existing User entity in the database.
     * 
     * @param user the User to update
     * @return the updated User
     */
    @Override
    public User update(User user) {
        logger.info("Updating user ID: {}", user.getId());
        Session s = sessionFactory.getCurrentSession();
        s.update(user);
        return user;
    }

    /**
     * Deletes a User entity from the database.
     * 
     * @param user the User to delete
     */
    @Override
    public void delete(User user) {
        logger.info("Deleting user ID: {}", user.getId());
        Session s = sessionFactory.getCurrentSession();
        s.delete(user);
    }

    /**
     * Finds a User by its ID.
     * 
     * @param id the User ID
     * @return Optional containing the User if found
     */
    @Override
    public Optional<User> findById(Long id) {
        logger.debug("Finding user by ID: {}", id);
        Session s = sessionFactory.getCurrentSession();
        return Optional.ofNullable(s.get(User.class, id));
    }

    /**
     * Finds a User by their email address.
     * 
     * @param email the User's email
     * @return Optional containing the User if found
     */
    @Override
    public Optional<User> findByEmail(String email) {
        logger.debug("Finding user by email: {}", email);
        Session s = sessionFactory.getCurrentSession();
        Query<User> q = s.createQuery("from User where email = :e", User.class);
        q.setParameter("e", email);
        return q.uniqueResultOptional();
    }
}
