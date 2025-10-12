package com.yash.pcms.dao;

import com.yash.pcms.model.Catalog;
import java.util.List;
import java.util.Optional;

/**
 * Data Access Object interface for Catalog entity.
 * Provides methods for CRUD operations and retrieval.
 * 
 * @author Ishwar G
 */
public interface CatalogDao {

    /**
     * Saves a new Catalog entity.
     * 
     * @param catalog the Catalog to save
     * @return the saved Catalog
     */
    Catalog save(Catalog catalog);

    /**
     * Updates an existing Catalog entity.
     * 
     * @param catalog the Catalog to update
     * @return the updated Catalog
     */
    Catalog update(Catalog catalog);

    /**
     * Deletes a Catalog entity.
     * 
     * @param catalog the Catalog to delete
     */
    void delete(Catalog catalog);

    /**
     * Finds a Catalog by its ID.
     * 
     * @param id the Catalog ID
     * @return Optional containing the Catalog if found
     */
    Optional<Catalog> findById(Long id);

    /**
     * Retrieves all Catalog entities.
     * 
     * @return list of all Catalogs
     */
    List<Catalog> findAll();
}
