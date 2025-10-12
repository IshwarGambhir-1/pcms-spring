package com.yash.pcms.test;

import com.yash.pcms.dao.ProductDao;
import com.yash.pcms.dao.impl.ProductDaoImpl;
import com.yash.pcms.model.Catalog;
import com.yash.pcms.model.Product;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.junit.jupiter.api.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.Properties;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link ProductDaoImpl} using an in-memory H2 database.
 * Validates CRUD operations and search functionality for Product entities.
 * 
 * @author Ishwar G
 */
public class ProductDaoImplTest {

    private static SessionFactory sessionFactory;
    private ProductDao productDao;

    /**
     * Initializes the Hibernate SessionFactory with H2 in-memory configuration.
     */
    @BeforeAll
    static void setupSessionFactory() {
        Properties props = new Properties();
        props.put("hibernate.dialect", "org.hibernate.dialect.H2Dialect");
        props.put("hibernate.connection.driver_class", "org.h2.Driver");
        props.put("hibernate.connection.url", "jdbc:h2:mem:testdb;DB_CLOSE_DELAY=-1");
        props.put("hibernate.hbm2ddl.auto", "create-drop");
        props.put("hibernate.show_sql", "true");
        props.put("hibernate.current_session_context_class", "thread");

        sessionFactory = new Configuration()
                .addProperties(props)
                .addAnnotatedClass(Product.class)
                .addAnnotatedClass(Catalog.class)
                .buildSessionFactory();
    }

    /**
     * Closes the SessionFactory after all tests are complete.
     */
    @AfterAll
    static void tearDown() {
        if (sessionFactory != null) sessionFactory.close();
    }

    /**
     * Initializes the ProductDao before each test.
     */
    @BeforeEach
    void setup() {
        productDao = new ProductDaoImpl(sessionFactory);
    }

    /**
     * Ensures a catalog with the given name exists or creates one.
     * 
     * @param session the Hibernate session
     * @param name the catalog name
     * @return the existing or newly created catalog
     */
    private Catalog ensureCatalog(Session session, String name) {
        Catalog existing = session
                .createQuery("from Catalog c where c.name = :name", Catalog.class)
                .setParameter("name", name)
                .uniqueResult();
        if (existing != null) {
            return existing;
        }
        Catalog c = new Catalog();
        c.setName(name);
        session.save(c);
        return c;
    }

    /**
     * Creates a new Product instance with default values.
     * 
     * @param session the Hibernate session
     * @param name the product name
     * @return the product instance
     */
    private Product makeProduct(Session session, String name) {
        Product p = new Product();
        p.setName(name);
        p.setDescription("desc");
        p.setPrice(BigDecimal.TEN);
        p.setStock(5);
        p.setCategory(ensureCatalog(session, "Default Catalog"));
        return p;
    }

    /**
     * Tests saving a product and retrieving it by ID.
     */
    @Test
    void testSaveAndFindById() {
        Session session = sessionFactory.getCurrentSession();
        session.beginTransaction();
        Product saved = productDao.save(makeProduct(session, "Phone"));
        Long id = saved.getId();
        session.getTransaction().commit();
        session.close();

        session = sessionFactory.getCurrentSession();
        session.beginTransaction();
        Optional<Product> found = productDao.findById(id);
        session.getTransaction().commit();
        session.close();

        assertTrue(found.isPresent());
        assertEquals("Phone", found.get().getName());
    }

    /**
     * Tests updating a product's name.
     */
    @Test
    void testUpdate() {
        Session session = sessionFactory.getCurrentSession();
        session.beginTransaction();
        Product saved = productDao.save(makeProduct(session, "Tablet"));
        session.getTransaction().commit();
        session.close();

        session = sessionFactory.getCurrentSession();
        session.beginTransaction();
        saved.setName("Updated Tablet");
        Product updated = productDao.update(saved);
        session.getTransaction().commit();
        session.close();

        assertEquals("Updated Tablet", updated.getName());
    }

    /**
     * Tests deleting a product and verifying it's no longer retrievable.
     */
    @Test
    void testDelete() {
        Session session = sessionFactory.getCurrentSession();
        session.beginTransaction();
        Product saved = productDao.save(makeProduct(session, "TV"));
        Long id = saved.getId();
        session.getTransaction().commit();
        session.close();

        session = sessionFactory.getCurrentSession();
        session.beginTransaction();
        productDao.delete(saved);
        session.getTransaction().commit();
        session.close();

        session = sessionFactory.getCurrentSession();
        session.beginTransaction();
        Optional<Product> found = productDao.findById(id);
        session.getTransaction().commit();
        session.close();

        assertFalse(found.isPresent());
    }

    /**
     * Tests searching for products and counting results based on a keyword.
     */
    @Test
    void testFindAllAndCount() {
        Session session = sessionFactory.getCurrentSession();
        session.beginTransaction();
        productDao.save(makeProduct(session, "Laptop"));
        productDao.save(makeProduct(session, "Camera"));
        session.getTransaction().commit();
        session.close();

        session = sessionFactory.getCurrentSession();
        session.beginTransaction();
        List<Product> all = productDao.findAll(1, 10, "lap");
        long count = productDao.count("lap");
        session.getTransaction().commit();
        session.close();

        assertFalse(all.isEmpty());
        assertTrue(count > 0);
    }
}
