package com.yash.pcms.service.impl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.transaction.annotation.Transactional;

import com.yash.pcms.dao.CartDao;
import com.yash.pcms.dao.OrderDao;
import com.yash.pcms.dao.ProductDao;
import com.yash.pcms.model.Cart;
import com.yash.pcms.model.CartItem;
import com.yash.pcms.model.Order;
import com.yash.pcms.model.OrderItem;
import com.yash.pcms.model.Product;
import com.yash.pcms.model.User;
import com.yash.pcms.service.OrderService;

/**
 * Implementation of {@link OrderService} for managing order placement and retrieval.
 * Handles conversion of cart items to order items and stock updates.
 * 
 * @author Ishwar G
 */
@Transactional
public class OrderServiceImpl implements OrderService {

    private static final Logger logger = LoggerFactory.getLogger(OrderServiceImpl.class);

    private final OrderDao orderDao;
    private final CartDao cartDao;
    private final ProductDao productDao;

    /**
     * Constructs an OrderServiceImpl with required DAOs.
     * 
     * @param orderDao the DAO for order persistence
     * @param cartDao the DAO for cart access
     * @param productDao the DAO for product updates
     */
    public OrderServiceImpl(OrderDao orderDao, CartDao cartDao, ProductDao productDao) {
        this.orderDao = orderDao;
        this.cartDao = cartDao;
        this.productDao = productDao;
    }

    /**
     * Places an order for the given user based on their cart contents.
     * Converts cart items to order items, updates stock, and clears the cart.
     * 
     * @param user the user placing the order
     * @return the saved order
     */
    @Override
    public Order placeOrder(User user) {
        logger.info("Placing order for user ID: {}", user.getId());
        Optional<Cart> opt = cartDao.findByUser(user);
        if (!opt.isPresent()) {
            logger.warn("Cart not found for user ID: {}", user.getId());
            throw new RuntimeException("Cart is empty");
        }

        Cart cart = opt.get();
        if (cart.getCartItems().isEmpty()) {
            logger.warn("Cart is empty for user ID: {}", user.getId());
            throw new RuntimeException("Cart is empty");
        }

        Order order = new Order();
        order.setUser(user);
        order.setOrderDate(LocalDateTime.now());
        order.setTotalAmount(cart.getTotalAmount());

        for (CartItem ci : cart.getCartItems()) {
            OrderItem oi = new OrderItem();
            oi.setProductName(ci.getProduct().getName());
            oi.setPrice(ci.getProduct().getPrice());
            oi.setQuantity(ci.getQuantity());
            oi.setOrder(order);
            order.getOrderItems().add(oi);

            Product p = productDao.findById(ci.getProduct().getId())
                .orElseThrow(() -> new RuntimeException("Product not found"));
            p.setStock(p.getStock() - ci.getQuantity());
            productDao.update(p);
            logger.debug("Reduced stock for product ID: {} by quantity: {}", p.getId(), ci.getQuantity());
        }

        Order saved = orderDao.save(order);
        logger.info("Order placed successfully with ID: {}", saved.getId());

        cart.getCartItems().clear();
        cart.setTotalAmount(java.math.BigDecimal.ZERO);
        cartDao.update(cart);
        logger.debug("Cart cleared for user ID: {}", user.getId());

        return saved;
    }

    /**
     * Finds an order by its ID.
     * 
     * @param id the order ID
     * @return an Optional containing the order if found
     */
    @Override
    public Optional<Order> findById(Long id) {
        logger.debug("Finding order by ID: {}", id);
        return orderDao.findById(id);
    }

    /**
     * Retrieves all orders placed by a specific user.
     * 
     * @param user the user
     * @return list of orders placed by the user
     */
    @Override
    public List<Order> findByUser(User user) {
        logger.debug("Retrieving orders for user ID: {}", user.getId());
        return orderDao.findByUser(user);
    }

    /**
     * Retrieves all orders in the system.
     * 
     * @return list of all orders
     */
    @Override
    public List<Order> findAll() {
        logger.debug("Retrieving all orders");
        return orderDao.findAll();
    }
}
