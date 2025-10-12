package com.yash.pcms.model;

import java.math.BigDecimal;

import javax.persistence.*;

/**
 * Represents an individual item within an order.
 * Contains product details, quantity, and price.
 * 
 * @author Ishwar G
 */
@Entity
@Table(name = "order_items")
public class OrderItem {

    /**
     * Unique identifier for the order item.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Name of the product in the order item.
     */
    private String productName;

    /**
     * Price of the product at the time of ordering.
     */
    private BigDecimal price;

    /**
     * Quantity of the product ordered.
     */
    private Integer quantity;

    /**
     * The order to which this item belongs.
     */
    @ManyToOne
    private Order order;

    /**
     * Gets the order item ID.
     * 
     * @return the order item ID
     */
    public Long getId() {
        return id;
    }

    /**
     * Sets the order item ID.
     * 
     * @param id the order item ID
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * Gets the product name.
     * 
     * @return the product name
     */
    public String getProductName() {
        return productName;
    }

    /**
     * Sets the product name.
     * 
     * @param productName the product name
     */
    public void setProductName(String productName) {
        this.productName = productName;
    }

    /**
     * Gets the price of the product.
     * 
     * @return the product price
     */
    public BigDecimal getPrice() {
        return price;
    }

    /**
     * Sets the price of the product.
     * 
     * @param price the product price
     */
    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    /**
     * Gets the quantity of the product ordered.
     * 
     * @return the quantity
     */
    public Integer getQuantity() {
        return quantity;
    }

    /**
     * Sets the quantity of the product ordered.
     * 
     * @param quantity the quantity
     */
    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    /**
     * Gets the order to which this item belongs.
     * 
     * @return the order
     */
    public Order getOrder() {
        return order;
    }

    /**
     * Sets the order to which this item belongs.
     * 
     * @param order the order
     */
    public void setOrder(Order order) {
        this.order = order;
    }
}
