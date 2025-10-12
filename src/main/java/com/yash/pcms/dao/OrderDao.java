package com.yash.pcms.dao;

import com.yash.pcms.model.Order;
import com.yash.pcms.model.User;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * Data Access Object interface for Order entity.
 * Provides methods for saving, retrieving, and querying orders.
 * 
 * @author Ishwar G
 */
public interface OrderDao {

    /**
     * Saves a new Order entity.
     * 
     * @param order the Order to save
     * @return the saved Order
     */
    Order save(Order order);

    /**
     * Finds an Order by its ID.
     * 
     * @param id the Order ID
     * @return Optional containing the Order if found
     */
    Optional<Order> findById(Long id);

    /**
     * Retrieves all orders placed by a specific user.
     * 
     * @param user the User whose orders are to be retrieved
     * @return list of orders for the user
     */
    List<Order> findByUser(User user);

    /**
     * Retrieves all orders in the system.
     * 
     * @return list of all orders
     */
    List<Order> findAll();

    /**
     * Retrieves orders based on the user's email.
     * 
     * @param email the user's email
     * @return list of orders matching the email
     */
    List<Order> findByUserEmail(String email);

    /**
     * Retrieves orders based on the user's email and a specific date.
     * 
     * @param email the user's email
     * @param date the date of the order
     * @return list of matching orders
     */
    List<Order> findByUserEmailAndDate(String email, LocalDateTime date);
}
