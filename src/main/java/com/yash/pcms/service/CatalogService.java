package com.yash.pcms.service;

import com.yash.pcms.model.Catalog;
import java.util.List;
import java.util.Optional;

/**
 * Service interface for managing product catalogs.
 * Provides methods to create, update, delete, and retrieve catalog data.
 * 
 * @author Ishwar G
 */
public interface CatalogService {

    /**
     * Creates a new catalog entry.
     * 
     * @param catalog the catalog to create
     * @return the created catalog
     */
    Catalog create(Catalog catalog);

    /**
     * Updates an existing catalog.
     * 
     * @param catalog the catalog with updated details
     * @return the updated catalog
     */
    Catalog update(Catalog catalog);

    /**
     * Deletes a catalog by its ID.
     * 
     * @param id the ID of the catalog to delete
     */
    void delete(Long id);

    /**
     * Finds a catalog by its ID.
     * 
     * @param id the ID of the catalog
     * @return an Optional containing the catalog if found
     */
    Optional<Catalog> findById(Long id);

    /**
     * Retrieves all catalogs in the system.
     * 
     * @return a list of all catalogs
     */
    List<Catalog> findAll();
}
