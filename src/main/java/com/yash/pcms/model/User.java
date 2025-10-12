package com.yash.pcms.model;

import javax.persistence.*;
import javax.validation.constraints.Email;
import javax.validation.constraints.NotEmpty;

/**
 * Represents a user in the system with authentication and role information.
 * Can be assigned roles such as "ADMIN" or "USER".
 * 
 * @author Ishwar G
 */
@Entity
@Table(name = "users")
public class User {

    /**
     * Unique identifier for the user.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Full name of the user. Cannot be empty.
     */
    @NotEmpty
    private String name;

    /**
     * Unique email address of the user. Must be valid and not null.
     */
    @Email
    @Column(unique = true, nullable = false)
    private String email;

    /**
     * Encrypted password for user authentication. Cannot be empty.
     */
    @NotEmpty
    private String password;

    /**
     * Role assigned to the user, e.g., "ADMIN" or "USER". Cannot be empty.
     */
    @NotEmpty
    private String role;

    /**
     * Gets the user ID.
     * 
     * @return the user ID
     */
    public Long getId() {
        return id;
    }

    /**
     * Sets the user ID.
     * 
     * @param id the user ID
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * Gets the user's full name.
     * 
     * @return the user's name
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the user's full name.
     * 
     * @param name the user's name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the user's email address.
     * 
     * @return the user's email
     */
    public String getEmail() {
        return email;
    }

    /**
     * Sets the user's email address.
     * 
     * @param email the user's email
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Gets the user's password.
     * 
     * @return the user's password
     */
    public String getPassword() {
        return password;
    }

    /**
     * Sets the user's password.
     * 
     * @param password the user's password
     */
    public void setPassword(String password) {
        this.password = password;
    }

    /**
     * Gets the user's role.
     * 
     * @return the user's role
     */
    public String getRole() {
        return role;
    }

    /**
     * Sets the user's role.
     * 
     * @param role the user's role
     */
    public void setRole(String role) {
        this.role = role;
    }
}
