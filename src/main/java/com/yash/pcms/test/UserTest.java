package com.yash.pcms.test;

import com.yash.pcms.model.User;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit test for verifying the basic field behavior of the {@link User} entity.
 * Ensures that getters and setters work as expected.
 * 
 * @author Ishwar G
 */
public class UserTest {

    /**
     * Tests setting and retrieving all fields of the User entity.
     */
    @Test
    void testUserFields() {
        User user = new User();
        user.setId(1L);
        user.setName("John Doe");
        user.setEmail("john@example.com");
        user.setPassword("secret");
        user.setRole("ADMIN");

        assertEquals(Long.valueOf(1L), user.getId());
        assertEquals("John Doe", user.getName());
        assertEquals("john@example.com", user.getEmail());
        assertEquals("secret", user.getPassword());
        assertEquals("ADMIN", user.getRole());
    }
}
