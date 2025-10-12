package com.yash.pcms.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.*;

/**
 * Represents a shopping cart associated with a user.
 * Contains cart items and the total amount.
 * 
 * @author Ishwar G
 */
@Entity
@Table(name = "carts")
public class Cart {

    /**
     * Unique identifier for the cart.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * The user who owns this cart.
     */
    @OneToOne
    private User user;

    /**
     * List of items in the cart.
     */
    @OneToMany(mappedBy = "cart", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    private List<CartItem> cartItems = new ArrayList<>();

    /**
     * Total monetary value of the cart.
     */
    private BigDecimal totalAmount = BigDecimal.ZERO;

    /**
     * Gets the cart ID.
     * 
     * @return the cart ID
     */
    public Long getId() {
        return id;
    }

    /**
     * Sets the cart ID.
     * 
     * @param id the cart ID
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * Gets the user associated with the cart.
     * 
     * @return the user
     */
    public User getUser() {
        return user;
    }

    /**
     * Sets the user associated with the cart.
     * 
     * @param user the user
     */
    public void setUser(User user) {
        this.user = user;
    }

    /**
     * Gets the list of cart items.
     * 
     * @return the list of cart items
     */
    public List<CartItem> getCartItems() {
        return cartItems;
    }

    /**
     * Sets the list of cart items.
     * 
     * @param cartItems the list of cart items
     */
    public void setCartItems(List<CartItem> cartItems) {
        this.cartItems = cartItems;
    }

    /**
     * Gets the total amount of the cart.
     * 
     * @return the total amount
     */
    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    /**
     * Sets the total amount of the cart.
     * 
     * @param totalAmount the total amount
     */
    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }
}
