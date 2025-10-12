package com.yash.pcms.model;

import javax.persistence.*;
import javax.validation.constraints.Min;

/**
 * Represents an individual item in a user's shopping cart.
 * Each CartItem is linked to a Product and belongs to a Cart.
 * 
 * @author Ishwar G
 */
@Entity
@Table(name = "cart_items")
public class CartItem {

    /**
     * Unique identifier for the cart item.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * The product associated with this cart item.
     */
    @ManyToOne
    private Product product;

    /**
     * Quantity of the product in the cart.
     * Must be at least 1.
     */
    @Min(1)
    private Integer quantity;

    /**
     * The cart to which this item belongs.
     */
    @ManyToOne
    private Cart cart;

    /**
     * Gets the cart item ID.
     * 
     * @return the cart item ID
     */
    public Long getId() {
        return id;
    }

    /**
     * Sets the cart item ID.
     * 
     * @param id the cart item ID
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * Gets the product associated with this cart item.
     * 
     * @return the product
     */
    public Product getProduct() {
        return product;
    }

    /**
     * Sets the product associated with this cart item.
     * 
     * @param product the product
     */
    public void setProduct(Product product) {
        this.product = product;
    }

    /**
     * Gets the quantity of the product.
     * 
     * @return the quantity
     */
    public Integer getQuantity() {
        return quantity;
    }

    /**
     * Sets the quantity of the product.
     * 
     * @param quantity the quantity
     */
    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    /**
     * Gets the cart to which this item belongs.
     * 
     * @return the cart
     */
    public Cart getCart() {
        return cart;
    }

    /**
     * Sets the cart to which this item belongs.
     * 
     * @param cart the cart
     */
    public void setCart(Cart cart) {
        this.cart = cart;
    }
}
