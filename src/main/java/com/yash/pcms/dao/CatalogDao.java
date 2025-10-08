package com.yash.pcms.dao;

import com.yash.pcms.model.Catalog;
import java.util.List;
import java.util.Optional;

public interface CatalogDao {
    Catalog save(Catalog catalog);
    Catalog update(Catalog catalog);
    void delete(Catalog catalog);
    Optional<Catalog> findById(Long id);
    List<Catalog> findAll();
}
