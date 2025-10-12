package com.yash.pcms.model;

import javax.persistence.*;
import javax.validation.constraints.NotEmpty;

/**
 * Represents a product catalog which groups related products.
 * Each catalog has a unique name and an optional description.
 * 
 * @author Ishwar G
 */
@Entity
@Table(name = "catalogs")
public class Catalog {

    /**
     * Unique identifier for the catalog.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Name of the catalog. Must be unique and not empty.
     */
    @NotEmpty
    @Column(unique = true)
    private String name;

    /**
     * Optional description of the catalog.
     */
    private String description;

    /**
     * Gets the catalog ID.
     * 
     * @return the catalog ID
     */
    public Long getId() {
        return id;
    }

    /**
     * Sets the catalog ID.
     * 
     * @param id the catalog ID
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * Gets the name of the catalog.
     * 
     * @return the catalog name
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the catalog.
     * 
     * @param name the catalog name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the description of the catalog.
     * 
     * @return the catalog description
     */
    public String getDescription() {
        return description;
    }

    /**
     * Sets the description of the catalog.
     * 
     * @param description the catalog description
     */
    public void setDescription(String description) {
        this.description = description;
    }
}
