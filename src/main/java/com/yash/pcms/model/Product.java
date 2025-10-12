package com.yash.pcms.model;

import java.math.BigDecimal;
import javax.persistence.*;
import javax.validation.constraints.*;

/**
 * Represents a product available in the system.
 * Includes details such as name, description, price, stock, image, and category.
 * 
 * @author Ishwar G
 */
@Entity
@Table(name = "products")
public class Product {

    /**
     * Unique identifier for the product.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Name of the product. Must be non-empty and within 255 characters.
     */
    @NotBlank(message = "Name is required")
    @Size(min = 1, max = 255)
    private String name;

    /**
     * Optional description of the product.
     */
    @Column(length = 2000)
    private String description;

    /**
     * Price of the product. Must be positive and not null.
     */
    @NotNull(message = "Price is required")
    @DecimalMin(value = "0.0", inclusive = true, message = "Price must be positive")
    private BigDecimal price;

    /**
     * Available stock quantity. Must be zero or more.
     */
    @NotNull(message = "Stock is required")
    @Min(value = 0, message = "Stock must be zero or more")
    private Integer stock;

    /**
     * Optional image URL representing the product.
     */
    @Column
    private String imageURL;

    /**
     * Category to which the product belongs. Must be selected.
     */
    @NotNull(message = "Category must be selected")
    @ManyToOne
    @JoinColumn(name = "catalog_id")
    private Catalog category;

    /**
     * Gets the product ID.
     * 
     * @return the product ID
     */
    public Long getId() {
        return id;
    }

    /**
     * Sets the product ID.
     * 
     * @param id the product ID
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * Gets the product name.
     * 
     * @return the product name
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the product name.
     * 
     * @param name the product name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the product description.
     * 
     * @return the product description
     */
    public String getDescription() {
        return description;
    }

    /**
     * Sets the product description.
     * 
     * @param description the product description
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Gets the product price.
     * 
     * @return the product price
     */
    public BigDecimal getPrice() {
        return price;
    }

    /**
     * Sets the product price.
     * 
     * @param price the product price
     */
    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    /**
     * Gets the stock quantity.
     * 
     * @return the stock quantity
     */
    public Integer getStock() {
        return stock;
    }

    /**
     * Sets the stock quantity.
     * 
     * @param stock the stock quantity
     */
    public void setStock(Integer stock) {
        this.stock = stock;
    }

    /**
     * Gets the image URL of the product.
     * 
     * @return the image URL
     */
    public String getImageURL() {
        return imageURL;
    }

    /**
     * Sets the image URL of the product.
     * 
     * @param imageURL the image URL
     */
    public void setImageURL(String imageURL) {
        this.imageURL = imageURL;
    }

    /**
     * Gets the category of the product.
     * 
     * @return the category
     */
    public Catalog getCategory() {
        return category;
    }

    /**
     * Sets the category of the product.
     * 
     * @param category the category
     */
    public void setCategory(Catalog category) {
        this.category = category;
    }
}
