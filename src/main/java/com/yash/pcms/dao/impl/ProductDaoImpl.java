package com.yash.pcms.dao.impl;

import java.util.List;
import java.util.Optional;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.transaction.annotation.Transactional;

import com.yash.pcms.dao.ProductDao;
import com.yash.pcms.model.Product;

/**
 * Implementation of ProductDao using Hibernate for persistence operations.
 * Handles CRUD operations and paginated product search.
 * 
 * @author Ishwar G
 */
@Transactional
public class ProductDaoImpl implements ProductDao {

    private static final Logger logger = LoggerFactory.getLogger(ProductDaoImpl.class);

    private final SessionFactory sessionFactory;

    /**
     * Constructor for injecting SessionFactory.
     * 
     * @param sessionFactory the Hibernate SessionFactory
     */
    public ProductDaoImpl(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    /**
     * Saves a new Product entity to the database.
     * 
     * @param product the Product to save
     * @return the saved Product
     */
    @Override
    public Product save(Product product) {
        logger.info("Saving product: {}", product.getName());
        sessionFactory.getCurrentSession().save(product);
        return product;
    }

    /**
     * Updates an existing Product entity in the database.
     * 
     * @param product the Product to update
     * @return the updated Product
     */
    @Override
    public Product update(Product product) {
        logger.info("Updating product ID: {}", product.getId());
        Session session = sessionFactory.getCurrentSession();
        return (Product) session.merge(product);
    }

    /**
     * Deletes a Product entity from the database.
     * 
     * @param product the Product to delete
     */
    @Override
    public void delete(Product product) {
        logger.info("Deleting product ID: {}", product.getId());
        Session session = sessionFactory.getCurrentSession();
        session.delete(session.contains(product) ? product : session.merge(product));
    }

    /**
     * Finds a Product by its ID.
     * 
     * @param id the Product ID
     * @return Optional containing the Product if found
     */
    @Override
    public Optional<Product> findById(Long id) {
        logger.debug("Finding product by ID: {}", id);
        Session session = sessionFactory.getCurrentSession();
        return Optional.ofNullable(session.get(Product.class, id));
    }

    /**
     * Retrieves a paginated list of Products matching the search criteria.
     * 
     * @param page the page number
     * @param size the number of items per page
     * @param search the search keyword (optional)
     * @return list of matching Products
     */
    @Override
    public List<Product> findAll(int page, int size, String search) {
        logger.debug("Retrieving products - page: {}, size: {}, search: {}", page, size, search);
        Session session = sessionFactory.getCurrentSession();
        String hql = "from Product p";
        if (search != null && !search.trim().isEmpty()) {
            hql += " where lower(p.name) like :search or lower(p.description) like :search";
        }
        Query<Product> query = session.createQuery(hql, Product.class);
        if (search != null && !search.trim().isEmpty()) {
            query.setParameter("search", "%" + search.toLowerCase() + "%");
        }
        query.setFirstResult((page - 1) * size);
        query.setMaxResults(size);
        return query.list();
    }

    /**
     * Counts the total number of Products matching the search criteria.
     * 
     * @param search the search keyword (optional)
     * @return total count of matching Products
     */
    @Override
    public long count(String search) {
        logger.debug("Counting products with search: {}", search);
        Session session = sessionFactory.getCurrentSession();
        String hql = "select count(p.id) from Product p";
        if (search != null && !search.trim().isEmpty()) {
            hql += " where lower(p.name) like :search or lower(p.description) like :search";
        }
        Query<Long> query = session.createQuery(hql, Long.class);
        if (search != null && !search.trim().isEmpty()) {
            query.setParameter("search", "%" + search.toLowerCase() + "%");
        }
        return query.uniqueResult();
    }
}
