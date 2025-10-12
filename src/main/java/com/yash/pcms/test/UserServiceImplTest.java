package com.yash.pcms.test;

import com.yash.pcms.dao.UserDao;
import com.yash.pcms.model.User;
import com.yash.pcms.service.UserService;
import com.yash.pcms.service.impl.UserServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link UserServiceImpl} using an in-memory {@link UserDao}.
 * Validates user registration and login behavior including password encoding.
 * 
 * @author Ishwar G
 */
public class UserServiceImplTest {

    private UserService userService;
    private InMemoryUserDao userDao;

    /**
     * Initializes the service and in-memory DAO before each test.
     */
    @BeforeEach
    void setup() {
        userDao = new InMemoryUserDao();
        userService = new UserServiceImpl(userDao, new BCryptPasswordEncoder());
    }

    /**
     * Tests that registering a user encodes the password and sets the default role.
     */
    @Test
    void testRegisterEncodesPasswordAndSetsRole() {
        User user = new User();
        user.setName("Alice");
        user.setEmail("alice@example.com");
        user.setPassword("plain");

        User saved = userService.register(user);

        assertNotNull(saved.getId());
        assertNotEquals("plain", saved.getPassword());
        assertEquals("USER", saved.getRole());
    }

    /**
     * Tests successful login with correct credentials.
     */
    @Test
    void testLoginSuccess() {
        User user = new User();
        user.setName("Bob");
        user.setEmail("bob@example.com");
        user.setPassword("mypwd");
        userService.register(user);

        assertTrue(userService.login("bob@example.com", "mypwd").isPresent());
    }

    /**
     * Tests failed login with incorrect password.
     */
    @Test
    void testLoginFailsWrongPassword() {
        User user = new User();
        user.setName("Charlie");
        user.setEmail("charlie@example.com");
        user.setPassword("pwd");
        userService.register(user);

        assertFalse(userService.login("charlie@example.com", "wrong").isPresent());
    }

    /**
     * Simple in-memory implementation of {@link UserDao} for testing purposes.
     */
    static class InMemoryUserDao implements UserDao {
        private final Map<Long, User> store = new HashMap<>();
        private long idCounter = 1;

        @Override
        public User save(User user) {
            if (user.getId() == null) user.setId(idCounter++);
            store.put(user.getId(), user);
            return user;
        }

        @Override
        public User update(User user) {
            store.put(user.getId(), user);
            return user;
        }

        @Override
        public void delete(User user) {
            store.remove(user.getId());
        }

        @Override
        public Optional<User> findById(Long id) {
            return Optional.ofNullable(store.get(id));
        }

        @Override
        public Optional<User> findByEmail(String email) {
            return store.values().stream()
                .filter(u -> u.getEmail().equals(email))
                .findFirst();
        }
    }
}
