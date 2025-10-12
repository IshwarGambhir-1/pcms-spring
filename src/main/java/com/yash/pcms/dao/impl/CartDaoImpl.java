package com.yash.pcms.dao.impl;

import java.util.Optional;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.yash.pcms.dao.CartDao;
import com.yash.pcms.model.Cart;
import com.yash.pcms.model.User;

/**
 * Implementation of CartDao using Hibernate for persistence operations.
 * 
 * @author Ishwar G
 */
public class CartDaoImpl implements CartDao {

    private static final Logger logger = LoggerFactory.getLogger(CartDaoImpl.class);

    private final SessionFactory sessionFactory;

    /**
     * Constructor for injecting SessionFactory.
     */
    public CartDaoImpl(SessionFactory sessionFactory) {
        this.sessionFactory= sessionFactory;
    }

    /**
     * Saves a new Cart entity to the database.
     */
    @Override
    public Cart save(Cart cart) {
        logger.info("Saving cart for user ID: {}", cart.getUser().getId());
        Session s = sessionFactory.getCurrentSession();
        s.save(cart);
        return cart;
    }

    /**
     * Updates an existing Cart entity in the database.
     */
    @Override
    public Cart update(Cart cart) {
        logger.info("Updating cart ID: {}", cart.getId());
        Session s = sessionFactory.getCurrentSession();
        s.update(cart);
        return cart;
    }

    /**
     * Deletes a Cart entity from the database.
     */
    @Override
    public void delete(Cart cart) {
        logger.info("Deleting cart ID: {}", cart.getId());
        Session s = sessionFactory.getCurrentSession();
        s.delete(cart);
    }

    /**
     * Finds a Cart by its ID.
     */
    @Override
    public Optional<Cart> findById(Long id) {
        logger.debug("Finding cart by ID: {}", id);
        Session s = sessionFactory.getCurrentSession();
        return Optional.ofNullable(s.get(Cart.class, id));
    }

    /**
     * Finds a Cart associated with a specific User.
     */
    @Override
    public Optional<Cart> findByUser(User user) {
        logger.debug("Finding cart for user ID: {}", user.getId());
        Session s = sessionFactory.getCurrentSession();
        Query<Cart> q = s.createQuery("from Cart c where c.user.id = :uid", Cart.class);
        q.setParameter("uid", user.getId());
        return q.uniqueResultOptional();
    }
}
