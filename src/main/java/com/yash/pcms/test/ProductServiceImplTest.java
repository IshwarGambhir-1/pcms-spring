package com.yash.pcms.test;

import com.yash.pcms.dao.CatalogDao;
import com.yash.pcms.dao.ProductDao;
import com.yash.pcms.model.Catalog;
import com.yash.pcms.model.Product;
import com.yash.pcms.service.ProductService;
import com.yash.pcms.service.impl.ProductServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link ProductServiceImpl} using in-memory fake DAO implementations.
 * Validates product creation, update, deletion, search, and count operations.
 * 
 * @author Ishwar G
 */
public class ProductServiceImplTest {

    private ProductService productService;
    private FakeProductDao fakeDao;

    /**
     * Initializes the service and fake DAO before each test.
     */
    @BeforeEach
    void setup() {
        fakeDao = new FakeProductDao();
        productService = new ProductServiceImpl(fakeDao, new FakeCatalogDao());
    }

    /**
     * Creates a product instance with default values.
     * 
     * @param name the product name
     * @return the product instance
     */
    private Product makeProduct(String name) {
        Product p = new Product();
        p.setName(name);
        p.setPrice(BigDecimal.TEN);
        p.setStock(5);
        p.setCategory(new Catalog());
        return p;
    }

    /**
     * Tests product creation and retrieval by ID.
     */
    @Test
    void testCreateAndFind() {
        Product saved = productService.create(makeProduct("Book"));
        assertNotNull(saved.getId());
        assertTrue(productService.findById(saved.getId()).isPresent());
    }

    /**
     * Tests updating a product's name.
     */
    @Test
    void testUpdate() {
        Product saved = productService.create(makeProduct("Pen"));
        saved.setName("Updated Pen");
        Product updated = productService.update(saved);
        assertEquals("Updated Pen", updated.getName());
    }

    /**
     * Tests deleting a product and verifying it's no longer retrievable.
     */
    @Test
    void testDelete() {
        Product saved = productService.create(makeProduct("Notebook"));
        Long id = saved.getId();
        productService.delete(id);
        assertFalse(productService.findById(id).isPresent());
    }

    /**
     * Tests listing and counting products based on a search keyword.
     */
    @Test
    void testListAndCount() {
        productService.create(makeProduct("Chair"));
        productService.create(makeProduct("Table"));
        List<Product> list = productService.list(1, 10, "chair");
        long count = productService.count("chair");
        assertFalse(list.isEmpty());
        assertTrue(count > 0);
    }

    // -------------------------------------------------
    // Fake DAO implementations (simple in-memory store)
    // -------------------------------------------------

    /**
     * Fake in-memory implementation of {@link ProductDao} for testing.
     */
    static class FakeProductDao implements ProductDao {
        private final Map<Long, Product> store = new HashMap<>();
        private long idCounter = 1;

        @Override
        public Product save(Product product) {
            if (product.getId() == null) product.setId(idCounter++);
            store.put(product.getId(), product);
            return product;
        }

        @Override
        public Product update(Product product) {
            store.put(product.getId(), product);
            return product;
        }

        @Override
        public void delete(Product product) {
            store.remove(product.getId());
        }

        @Override
        public Optional<Product> findById(Long id) {
            return Optional.ofNullable(store.get(id));
        }

        @Override
        public List<Product> findAll(int page, int size, String search) {
            return store.values().stream()
                    .filter(p -> search == null || search.isBlank()
                            || p.getName().toLowerCase().contains(search.toLowerCase())
                            || (p.getDescription() != null && p.getDescription().toLowerCase().contains(search.toLowerCase())))
                    .skip((long) (page - 1) * size)
                    .limit(size)
                    .toList();
        }

        @Override
        public long count(String search) {
            return store.values().stream()
                    .filter(p -> search == null || search.isBlank()
                            || p.getName().toLowerCase().contains(search.toLowerCase())
                            || (p.getDescription() != null && p.getDescription().toLowerCase().contains(search.toLowerCase())))
                    .count();
        }
    }

    /**
     * Stub implementation of {@link CatalogDao} for testing.
     * No behavior needed for current test coverage.
     */
    static class FakeCatalogDao implements CatalogDao {

        @Override
        public Catalog save(Catalog catalog) {
            return null;
        }

        @Override
        public Catalog update(Catalog catalog) {
            return null;
        }

        @Override
        public void delete(Catalog catalog) {}

        @Override
        public Optional<Catalog> findById(Long id) {
            return Optional.empty();
        }

        @Override
        public List<Catalog> findAll() {
            return null;
        }
    }
}
