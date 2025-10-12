package com.yash.pcms.test;

import com.yash.pcms.model.Catalog;
import com.yash.pcms.model.Product;
import org.junit.jupiter.api.Test;

import javax.validation.*;
import java.math.BigDecimal;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for validating constraints on the {@link Product} entity.
 * Ensures that bean validation annotations behave as expected.
 * 
 * @author Ishwar G
 */
public class ProductTest {

    /**
     * Validator instance used to validate Product constraints.
     */
    private final Validator validator = Validation.buildDefaultValidatorFactory().getValidator();

    /**
     * Validates that a properly constructed Product passes all constraints.
     */
    @Test
    void testValidProduct() {
        Product p = new Product();
        p.setName("Laptop");
        p.setDescription("Gaming laptop");
        p.setPrice(new BigDecimal("1200.00"));
        p.setStock(10);
        p.setImageURL("http://example.com/laptop.png");
        p.setCategory(new Catalog());

        Set<ConstraintViolation<Product>> violations = validator.validate(p);
        assertTrue(violations.isEmpty(), "Expected no violations for a valid product");
    }

    /**
     * Validates that a Product without a name triggers a constraint violation.
     */
    @Test
    void testNameIsRequired() {
        Product p = new Product();
        p.setPrice(BigDecimal.TEN);
        p.setStock(5);
        p.setCategory(new Catalog());

        Set<ConstraintViolation<Product>> violations = validator.validate(p);
        assertFalse(violations.isEmpty(), "Expected violations when name is missing");
    }

    /**
     * Validates that a Product with a negative price triggers a constraint violation.
     */
    @Test
    void testPriceMustBePositive() {
        Product p = new Product();
        p.setName("Phone");
        p.setPrice(new BigDecimal("-5")); // invalid
        p.setStock(1);
        p.setCategory(new Catalog());

        Set<ConstraintViolation<Product>> violations = validator.validate(p);

        assertTrue(
            violations.stream().anyMatch(v -> v.getMessage().contains("Price must be positive")),
            "Expected violation for negative price"
        );
    }

    /**
     * Validates that a Product with negative stock triggers a constraint violation.
     */
    @Test
    void testStockMustBeZeroOrMore() {
        Product p = new Product();
        p.setName("Headphones");
        p.setPrice(BigDecimal.ONE);
        p.setStock(-3); // invalid
        p.setCategory(new Catalog());

        Set<ConstraintViolation<Product>> violations = validator.validate(p);

        assertTrue(
            violations.stream().anyMatch(v -> v.getMessage().contains("Stock must be zero or more")),
            "Expected violation for negative stock"
        );
    }
}
