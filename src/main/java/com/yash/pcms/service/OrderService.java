package com.yash.pcms.service;

import com.yash.pcms.model.Order;
import com.yash.pcms.model.User;
import java.util.List;
import java.util.Optional;

/**
 * Service interface for managing customer orders.
 * Provides methods to place, retrieve, and list orders.
 * 
 * @author Ishwar G
 */
public interface OrderService {

    /**
     * Places a new order for the given user based on their cart contents.
     * 
     * @param user the user placing the order
     * @return the newly created order
     */
    Order placeOrder(User user);

    /**
     * Finds an order by its unique ID.
     * 
     * @param id the ID of the order
     * @return an Optional containing the order if found
     */
    Optional<Order> findById(Long id);

    /**
     * Retrieves all orders placed by a specific user.
     * 
     * @param user the user whose orders are to be retrieved
     * @return a list of the user's orders
     */
    List<Order> findByUser(User user);

    /**
     * Retrieves all orders in the system.
     * 
     * @return a list of all orders
     */
    List<Order> findAll();
}
