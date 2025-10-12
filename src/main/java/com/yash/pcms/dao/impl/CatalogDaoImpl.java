package com.yash.pcms.dao.impl;

import java.util.List;
import java.util.Optional;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.yash.pcms.dao.CatalogDao;
import com.yash.pcms.model.Catalog;

/**
 * Implementation of CatalogDao using Hibernate for persistence operations.
 * 
 * @author Ishwar G
 */
public class CatalogDaoImpl implements CatalogDao {

    private static final Logger logger = LoggerFactory.getLogger(CatalogDaoImpl.class);

    private final SessionFactory sessionFactory;

    /**
     * Constructor for injecting SessionFactory.
     */
    public CatalogDaoImpl(SessionFactory sessionFactory) {
        this.sessionFactory= sessionFactory;
    }

    /**
     * Saves a new Catalog entity to the database.
     */
    @Override
    public Catalog save(Catalog catalog) {
        logger.info("Saving catalog: {}", catalog.getName());
        Session s = sessionFactory.getCurrentSession();
        s.save(catalog);
        return catalog;
    }

    /**
     * Updates an existing Catalog entity in the database.
     */
    @Override
    public Catalog update(Catalog catalog) {
        logger.info("Updating catalog ID: {}", catalog.getId());
        Session s = sessionFactory.getCurrentSession();
        s.update(catalog);
        return catalog;
    }

    /**
     * Deletes a Catalog entity from the database.
     */
    @Override
    public void delete(Catalog catalog) {
        logger.info("Deleting catalog ID: {}", catalog.getId());
        Session s = sessionFactory.getCurrentSession();
        s.delete(catalog);
    }

    /**
     * Finds a Catalog by its ID.
     */
    @Override
    public Optional<Catalog> findById(Long id) {
        logger.debug("Finding catalog by ID: {}", id);
        Session s = sessionFactory.getCurrentSession();
        return Optional.ofNullable(s.get(Catalog.class, id));
    }

    /**
     * Retrieves all Catalog entities from the database.
     */
    @Override
    public List<Catalog> findAll() {
        logger.debug("Retrieving all catalogs");
        Session s = sessionFactory.getCurrentSession();
        return s.createQuery("from Catalog", Catalog.class).list();
    }
}
