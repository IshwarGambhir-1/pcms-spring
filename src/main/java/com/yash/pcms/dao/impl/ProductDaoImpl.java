package com.yash.pcms.dao.impl;

import java.util.List;
import java.util.Optional;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.transaction.annotation.Transactional;

import com.yash.pcms.dao.ProductDao;
import com.yash.pcms.model.Product;

@Transactional
public class ProductDaoImpl implements ProductDao {

    private final SessionFactory sessionFactory;

    public ProductDaoImpl(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    @Override
    public Product save(Product product) {
        System.out.println("DAO: Saving product " + product.getName());
        sessionFactory.getCurrentSession().save(product);
        return product;
    }


    @Override
    public Product update(Product product) {
        Session session = sessionFactory.getCurrentSession();
        return (Product) session.merge(product);
    }

    @Override
    public void delete(Product product) {
        Session session = sessionFactory.getCurrentSession();
        session.delete(session.contains(product) ? product : session.merge(product));
    }

    @Override
    public Optional<Product> findById(Long id) {
        Session session = sessionFactory.getCurrentSession();
        return Optional.ofNullable(session.get(Product.class, id));
    }

    @Override
    public List<Product> findAll(int page, int size, String search) {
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

    @Override
    public long count(String search) {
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
