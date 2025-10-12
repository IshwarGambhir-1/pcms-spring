package com.yash.pcms.service.impl;

import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.transaction.annotation.Transactional;

import com.yash.pcms.dao.CatalogDao;
import com.yash.pcms.model.Catalog;
import com.yash.pcms.service.CatalogService;

/**
 * Implementation of {@link CatalogService} for managing product catalogs.
 * Provides operations to create, update, delete, and retrieve catalog entries.
 * 
 * @author Ishwar G
 */
@Transactional
public class CatalogServiceImpl implements CatalogService {

    private static final Logger logger = LoggerFactory.getLogger(CatalogServiceImpl.class);

    private final CatalogDao catalogDao;

    /**
     * Constructs a CatalogServiceImpl with the required DAO.
     * 
     * @param catalogDao the DAO for catalog persistence
     */
    public CatalogServiceImpl(CatalogDao catalogDao) {
        this.catalogDao = catalogDao;
    }

    /**
     * Creates a new catalog entry.
     * 
     * @param catalog the catalog to create
     * @return the created catalog
     */
    @Override
    public Catalog create(Catalog catalog) {
        logger.info("Creating catalog: {}", catalog.getName());
        return catalogDao.save(catalog);
    }

    /**
     * Updates an existing catalog.
     * 
     * @param catalog the catalog with updated details
     * @return the updated catalog
     */
    @Override
    public Catalog update(Catalog catalog) {
        logger.info("Updating catalog ID: {}", catalog.getId());
        return catalogDao.update(catalog);
    }

    /**
     * Deletes a catalog by its ID.
     * 
     * @param id the ID of the catalog to delete
     */
    @Override
    public void delete(Long id) {
        logger.info("Deleting catalog ID: {}", id);
        Optional<Catalog> c = catalogDao.findById(id);
        c.ifPresent(cat -> catalogDao.delete(cat));
    }

    /**
     * Finds a catalog by its ID.
     * 
     * @param id the ID of the catalog
     * @return an Optional containing the catalog if found
     */
    @Override
    public Optional<Catalog> findById(Long id) {
        logger.debug("Finding catalog by ID: {}", id);
        return catalogDao.findById(id);
    }

    /**
     * Retrieves all catalogs in the system.
     * 
     * @return a list of all catalogs
     */
    @Override
    public List<Catalog> findAll() {
        logger.debug("Retrieving all catalogs");
        return catalogDao.findAll();
    }
}
