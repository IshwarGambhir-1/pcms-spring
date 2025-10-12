package com.yash.pcms.dao.impl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.yash.pcms.dao.OrderDao;
import com.yash.pcms.model.Order;
import com.yash.pcms.model.User;

/**
 * Implementation of OrderDao using Hibernate for persistence operations.
 * 
 * @author Ishwar G
 */
public class OrderDaoImpl implements OrderDao {

    private static final Logger logger = LoggerFactory.getLogger(OrderDaoImpl.class);

    private final SessionFactory sessionFactory;

    /**
     * Constructor for injecting SessionFactory.
     */
    public OrderDaoImpl(SessionFactory sessionFactory) {
        this.sessionFactory= sessionFactory;
    }

    /**
     * Saves a new Order entity to the database.
     */
    @Override
    public Order save(Order order) {
        logger.info("Saving order for user ID: {}", order.getUser().getId());
        Session s = sessionFactory.getCurrentSession();
        s.save(order);
        return order;
    }

    /**
     * Finds an Order by its ID.
     */
    @Override
    public Optional<Order> findById(Long id) {
        logger.debug("Finding order by ID: {}", id);
        Session s = sessionFactory.getCurrentSession();
        return Optional.ofNullable(s.get(Order.class, id));
    }

    /**
     * Retrieves all orders placed by a specific user.
     */
    @Override
    public List<Order> findByUser(User user) {
        logger.debug("Retrieving orders for user ID: {}", user.getId());
        Session s = sessionFactory.getCurrentSession();
        Query<Order> q = s.createQuery("from Order o where o.user.id = :uid order by o.orderDate desc", Order.class);
        q.setParameter("uid", user.getId());
        return q.list();
    }

    /**
     * Retrieves all orders in the system.
     */
    @Override
    public List<Order> findAll() {
        logger.debug("Retrieving all orders");
        Session s = sessionFactory.getCurrentSession();
        return s.createQuery("from Order o order by o.orderDate desc", Order.class).list();
    }

    /**
     * Retrieves orders based on the user's email.
     */
    @Override
    public List<Order> findByUserEmail(String email) {
        logger.debug("Retrieving orders for email: {}", email);
        Session s = sessionFactory.getCurrentSession();
        Query<Order> q = s.createQuery(
            "from Order o where lower(o.user.email) = :email order by o.orderDate desc", Order.class);
        q.setParameter("email", email.toLowerCase());
        return q.list();
    }

    /**
     * Retrieves orders based on the user's email and a specific date.
     */
    @Override
    public List<Order> findByUserEmailAndDate(String email, LocalDateTime date) {
        logger.debug("Retrieving orders for email: {} on date: {}", email, date.toLocalDate());
        Session s = sessionFactory.getCurrentSession();
        Query<Order> q = s.createQuery(
            "from Order o where lower(o.user.email) = :email and date(o.orderDate) = :date order by o.orderDate desc", Order.class);
        q.setParameter("email", email.toLowerCase());
        q.setParameter("date", date.toLocalDate()); // Extract date portion
        return q.list();
    }
}
