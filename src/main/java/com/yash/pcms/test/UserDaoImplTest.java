package com.yash.pcms.test;

import com.yash.pcms.dao.UserDao;
import com.yash.pcms.dao.impl.UserDaoImpl;
import com.yash.pcms.model.User;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.junit.jupiter.api.*;

import java.util.Optional;
import java.util.Properties;
import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link UserDaoImpl} using an in-memory H2 database.
 * Validates CRUD operations for the {@link User} entity.
 * 
 * @author Ishwar G
 */
public class UserDaoImplTest {

    private static SessionFactory sessionFactory;
    private UserDao userDao;
    private static final AtomicInteger counter = new AtomicInteger(1);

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
                .addAnnotatedClass(User.class)
                .buildSessionFactory();
    }

    /**
     * Closes the SessionFactory after all tests are complete.
     */
    @AfterAll
    static void tearDownSessionFactory() {
        if (sessionFactory != null) {
            sessionFactory.close();
        }
    }

    /**
     * Initializes the UserDao before each test.
     */
    @BeforeEach
    void setup() {
        userDao = new UserDaoImpl(sessionFactory);
    }

    /**
     * Creates a new User instance with unique email and default values.
     * 
     * @return a new User object
     */
    private User makeUser() {
        int id = counter.getAndIncrement();
        User u = new User();
        u.setName("User " + id);
        u.setEmail("user" + id + "@example.com");
        u.setPassword("pwd" + id);
        u.setRole("USER");
        return u;
    }

    /**
     * Tests saving a user and retrieving it by ID.
     */
    @Test
    void testSaveAndFindById() {
        Session session = sessionFactory.getCurrentSession();
        session.beginTransaction();

        User saved = userDao.save(makeUser());
        Long id = saved.getId();

        session.getTransaction().commit();
        session.close();

        session = sessionFactory.getCurrentSession();
        session.beginTransaction();
        Optional<User> found = userDao.findById(id);
        session.getTransaction().commit();
        session.close();

        assertTrue(found.isPresent());
        assertEquals("User " + id, found.get().getName());
    }

    /**
     * Tests finding a user by their email address.
     */
    @Test
    void testFindByEmail() {
        Session session = sessionFactory.getCurrentSession();
        session.beginTransaction();
        User saved = userDao.save(makeUser());
        String email = saved.getEmail();
        session.getTransaction().commit();
        session.close();

        session = sessionFactory.getCurrentSession();
        session.beginTransaction();
        Optional<User> found = userDao.findByEmail(email);
        session.getTransaction().commit();
        session.close();

        assertTrue(found.isPresent());
    }

    /**
     * Tests updating a user's name.
     */
    @Test
    void testUpdateUser() {
        Session session = sessionFactory.getCurrentSession();
        session.beginTransaction();
        User saved = userDao.save(makeUser());
        session.getTransaction().commit();
        session.close();

        session = sessionFactory.getCurrentSession();
        session.beginTransaction();
        saved.setName("Updated Name");
        User updated = userDao.update(saved);
        session.getTransaction().commit();
        session.close();

        assertEquals("Updated Name", updated.getName());
    }

    /**
     * Tests deleting a user and verifying they are no longer retrievable.
     */
    @Test
    void testDeleteUser() {
        Session session = sessionFactory.getCurrentSession();
        session.beginTransaction();
        User saved = userDao.save(makeUser());
        Long id = saved.getId();
        session.getTransaction().commit();
        session.close();

        session = sessionFactory.getCurrentSession();
        session.beginTransaction();
        userDao.delete(saved);
        session.getTransaction().commit();
        session.close();

        session = sessionFactory.getCurrentSession();
        session.beginTransaction();
        Optional<User> found = userDao.findById(id);
        session.getTransaction().commit();
        session.close();

        assertFalse(found.isPresent());
    }
}
