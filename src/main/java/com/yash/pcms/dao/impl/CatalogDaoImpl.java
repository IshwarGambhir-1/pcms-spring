package com.yash.pcms.dao.impl;

import java.util.List;
import java.util.Optional;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

import com.yash.pcms.dao.CatalogDao;
import com.yash.pcms.model.Catalog;

public class CatalogDaoImpl implements CatalogDao {

    private final SessionFactory sessionFactory;

    public CatalogDaoImpl(SessionFactory sessionFactory) {
        this.sessionFactory= sessionFactory;
    }

    @Override
    public Catalog save(Catalog catalog) {
        Session s = sessionFactory.getCurrentSession();
        s.save(catalog);
        return catalog;
    }

    @Override
    public Catalog update(Catalog catalog) {
        Session s = sessionFactory.getCurrentSession();
        s.update(catalog);
        return catalog;
    }

    @Override
    public void delete(Catalog catalog) {
        Session s = sessionFactory.getCurrentSession();
        s.delete(catalog);
    }

    @Override
    public Optional<Catalog> findById(Long id) {
        Session s = sessionFactory.getCurrentSession();
        return Optional.ofNullable(s.get(Catalog.class, id));
    }

    @Override
    public List<Catalog> findAll() {
        Session s = sessionFactory.getCurrentSession();
        return s.createQuery("from Catalog", Catalog.class).list();
    }
}
