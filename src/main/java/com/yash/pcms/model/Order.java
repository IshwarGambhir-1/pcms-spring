package com.yash.pcms.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.*;

/**
 * Represents a customer's order containing multiple items,
 * associated with a user and timestamped with an order date.
 * 
 * @author Ishwar G
 */
@Entity
@Table(name = "orders")
public class Order {

    /**
     * Unique identifier for the order.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * The user who placed the order.
     */
    @ManyToOne
    private User user;

    /**
     * Total monetary value of the order.
     */
    private BigDecimal totalAmount;

    /**
     * Date and time when the order was placed.
     */
    private LocalDateTime orderDate;

    /**
     * List of items included in the order.
     */
    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    private List<OrderItem> orderItems = new ArrayList<>();

    /**
     * Gets the order ID.
     * 
     * @return the order ID
     */
    public Long getId() {
        return id;
    }

    /**
     * Sets the order ID.
     * 
     * @param id the order ID
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * Gets the user who placed the order.
     * 
     * @return the user
     */
    public User getUser() {
        return user;
    }

    /**
     * Sets the user who placed the order.
     * 
     * @param user the user
     */
    public void setUser(User user) {
        this.user = user;
    }

    /**
     * Gets the total amount of the order.
     * 
     * @return the total amount
     */
    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    /**
     * Sets the total amount of the order.
     * 
     * @param totalAmount the total amount
     */
    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    /**
     * Gets the date and time the order was placed.
     * 
     * @return the order date
     */
    public LocalDateTime getOrderDate() {
        return orderDate;
    }

    /**
     * Sets the date and time the order was placed.
     * 
     * @param orderDate the order date
     */
    public void setOrderDate(LocalDateTime orderDate) {
        this.orderDate = orderDate;
    }

    /**
     * Gets the list of items in the order.
     * 
     * @return the list of order items
     */
    public List<OrderItem> getOrderItems() {
        return orderItems;
    }

    /**
     * Sets the list of items in the order.
     * 
     * @param orderItems the list of order items
     */
    public void setOrderItems(List<OrderItem> orderItems) {
        this.orderItems = orderItems;
    }
}
