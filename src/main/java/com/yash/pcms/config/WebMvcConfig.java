package com.yash.pcms.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.Ordered;
import org.springframework.web.servlet.HandlerExceptionResolver;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.servlet.view.InternalResourceViewResolver;

import com.yash.pcms.dao.*;
import com.yash.pcms.dao.impl.*;
import com.yash.pcms.service.*;
import com.yash.pcms.service.impl.*;
import com.yash.pcms.exception.GlobalExceptionHandler;

/**
 * Web MVC configuration class for setting up view resolvers, resource handlers,
 * and application beans including DAOs, services, controllers, and exception handlers.
 * 
 * @author Ishwar G
 */
@EnableWebMvc
@Configuration
@ComponentScan(basePackages = "com.yash.pcms")
public class WebMvcConfig implements WebMvcConfigurer {

    private static final Logger logger = LoggerFactory.getLogger(WebMvcConfig.class);

    /**
     * Configures the view resolver for JSP views.
     * 
     * @return InternalResourceViewResolver instance
     */
    @Bean
    public InternalResourceViewResolver viewResolver() {
        logger.debug("Configuring InternalResourceViewResolver");
        InternalResourceViewResolver vr = new InternalResourceViewResolver();
        vr.setPrefix("/WEB-INF/views/");
        vr.setSuffix(".jsp");
        vr.setOrder(Ordered.LOWEST_PRECEDENCE - 10);
        return vr;
    }

    /**
     * Adds resource handlers for serving static resources.
     * 
     * @param registry ResourceHandlerRegistry instance
     */
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        logger.debug("Registering resource handler for /resources/**");
        registry.addResourceHandler("/resources/**").addResourceLocations("/resources/");
    }

    // Infrastructure beans

    /**
     * Provides a BCryptPasswordEncoder bean for password hashing.
     * 
     * @return BCryptPasswordEncoder instance
     */
    @Bean
    public org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder passwordEncoder() {
        logger.debug("Creating BCryptPasswordEncoder bean");
        return new org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder();
    }

    // DAO beans

    /**
     * Provides UserDao implementation.
     */
    @Bean
    public UserDao userDao(org.hibernate.SessionFactory sessionFactory) {
        logger.debug("Creating UserDao bean");
        return new UserDaoImpl(sessionFactory);
    }

    /**
     * Provides CatalogDao implementation.
     */
    @Bean
    public CatalogDao catalogDao(org.hibernate.SessionFactory sessionFactory) {
        logger.debug("Creating CatalogDao bean");
        return new CatalogDaoImpl(sessionFactory);
    }

    /**
     * Provides ProductDao implementation.
     */
    @Bean
    public ProductDao productDao(org.hibernate.SessionFactory sessionFactory) {
        logger.debug("Creating ProductDao bean");
        return new ProductDaoImpl(sessionFactory);
    }

    /**
     * Provides CartDao implementation.
     */
    @Bean
    public CartDao cartDao(org.hibernate.SessionFactory sessionFactory) {
        logger.debug("Creating CartDao bean");
        return new CartDaoImpl(sessionFactory);
    }

    /**
     * Provides OrderDao implementation.
     */
    @Bean
    public OrderDao orderDao(org.hibernate.SessionFactory sessionFactory) {
        logger.debug("Creating OrderDao bean");
        return new OrderDaoImpl(sessionFactory);
    }

    // Service beans

    /**
     * Provides UserService implementation.
     */
    @Bean
    public UserService userService(UserDao userDao, org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder passwordEncoder) {
        logger.debug("Creating UserService bean");
        return new UserServiceImpl(userDao, passwordEncoder);
    }

    /**
     * Provides CatalogService implementation.
     */
    @Bean
    public CatalogService catalogService(CatalogDao catalogDao) {
        logger.debug("Creating CatalogService bean");
        return new CatalogServiceImpl(catalogDao);
    }

    /**
     * Provides ProductService implementation.
     */
    @Bean
    public ProductService productService(ProductDao productDao, CatalogDao catalogDao) {
        logger.debug("Creating ProductService bean");
        return new ProductServiceImpl(productDao, catalogDao);
    }

    /**
     * Provides CartService implementation.
     */
    @Bean
    public CartService cartService(CartDao cartDao, ProductDao productDao, UserDao userDao) {
        logger.debug("Creating CartService bean");
        return new CartServiceImpl(cartDao, productDao, userDao);
    }

    /**
     * Provides OrderService implementation.
     */
    @Bean
    public OrderService orderService(OrderDao orderDao, CartDao cartDao, ProductDao productDao) {
        logger.debug("Creating OrderService bean");
        return new OrderServiceImpl(orderDao, cartDao, productDao);
    }

    // Controller beans (optional if using @Controller and component scanning)

    /**
     * Provides AuthController bean.
     */
    @Bean
    public com.yash.pcms.controller.AuthController authController(UserService userService) {
        logger.debug("Creating AuthController bean");
        return new com.yash.pcms.controller.AuthController(userService);
    }

    /**
     * Provides AdminController bean.
     */
    @Bean
    public com.yash.pcms.controller.AdminController adminController(ProductService productService, CatalogService catalogService) {
        logger.debug("Creating AdminController bean");
        return new com.yash.pcms.controller.AdminController(productService, catalogService);
    }

    /**
     * Provides UserController bean.
     */
    @Bean
    public com.yash.pcms.controller.UserController userController(ProductService productService) {
        logger.debug("Creating UserController bean");
        return new com.yash.pcms.controller.UserController(productService);
    }

    /**
     * Provides CartController bean.
     */
    @Bean
    public com.yash.pcms.controller.CartController cartController(CartService cartService, ProductService productService) {
        logger.debug("Creating CartController bean");
        return new com.yash.pcms.controller.CartController(cartService, productService);
    }

    /**
     * Provides OrderController bean.
     */
    @Bean
    public com.yash.pcms.controller.OrderController orderController(OrderService orderService) {
        logger.debug("Creating OrderController bean");
        return new com.yash.pcms.controller.OrderController(orderService);
    }

    // Global exception handler

    /**
     * Registers a global exception handler.
     * 
     * @return HandlerExceptionResolver instance
     */
    @Bean
    public HandlerExceptionResolver globalExceptionHandler() {
        logger.debug("Registering GlobalExceptionHandler");
        return new GlobalExceptionHandler();
    }
}
