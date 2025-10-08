package com.yash.pcms.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.transaction.annotation.Transactional;

import com.yash.pcms.dao.CatalogDao;
import com.yash.pcms.model.Catalog;
import com.yash.pcms.service.CatalogService;

@Transactional
public class CatalogServiceImpl implements CatalogService {

    private final CatalogDao catalogDao;

    public CatalogServiceImpl(CatalogDao catalogDao) {
        this.catalogDao= catalogDao;
    }

    @Override
    public Catalog create(Catalog catalog) {
        return catalogDao.save(catalog);
    }

    @Override
    public Catalog update(Catalog catalog) {
        return catalogDao.update(catalog);
    }

    @Override
    public void delete(Long id) {
        Optional<Catalog> c = catalogDao.findById(id);
        c.ifPresent(cat -> catalogDao.delete(cat));
    }

    @Override
    public Optional<Catalog> findById(Long id) {
        return catalogDao.findById(id);
    }

    @Override
    public List<Catalog> findAll() {
        return catalogDao.findAll();
    }
}
