package com.yash.pcms.service;

import com.yash.pcms.model.Catalog;
import java.util.List;
import java.util.Optional;

public interface CatalogService {
    Catalog create(Catalog catalog);
    Catalog update(Catalog catalog);
    void delete(Long id);
    Optional<Catalog> findById(Long id);
    List<Catalog> findAll();
}
