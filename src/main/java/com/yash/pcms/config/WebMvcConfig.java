package com.yash.pcms.config;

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

@EnableWebMvc
@Configuration
@ComponentScan(basePackages = "com.yash.pcms")
public class WebMvcConfig implements WebMvcConfigurer {

    @Bean
    public InternalResourceViewResolver viewResolver() {
        InternalResourceViewResolver vr = new InternalResourceViewResolver();
        vr.setPrefix("/WEB-INF/views/");
        vr.setSuffix(".jsp");
        vr.setOrder(Ordered.LOWEST_PRECEDENCE - 10);
        return vr;
    }

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // serve static resources placed under src/main/webapp/resources/
        registry.addResourceHandler("/resources/**").addResourceLocations("/resources/");
    }

    /*
     * Infrastructure beans
     */
    @Bean
    public org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder passwordEncoder() {
        return new org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder();
    }

    /*
     * DAO beans
     */
    @Bean
    public UserDao userDao(org.hibernate.SessionFactory sessionFactory) {
        return new UserDaoImpl(sessionFactory);
    }

    @Bean
    public CatalogDao catalogDao(org.hibernate.SessionFactory sessionFactory) {
        return new CatalogDaoImpl(sessionFactory);
    }

    @Bean
    public ProductDao productDao(org.hibernate.SessionFactory sessionFactory) {
        return new ProductDaoImpl(sessionFactory);
    }

    @Bean
    public CartDao cartDao(org.hibernate.SessionFactory sessionFactory) {
        return new CartDaoImpl(sessionFactory);
    }

    @Bean
    public OrderDao orderDao(org.hibernate.SessionFactory sessionFactory) {
        return new OrderDaoImpl(sessionFactory);
    }

    /*
     * Service beans
     */
    @Bean
    public UserService userService(UserDao userDao, org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder passwordEncoder) {
        return new UserServiceImpl(userDao, passwordEncoder);
    }

    @Bean
    public CatalogService catalogService(CatalogDao catalogDao) {
        return new CatalogServiceImpl(catalogDao);
    }

    @Bean
    public ProductService productService(ProductDao productDao, CatalogDao catalogDao) {
        return new ProductServiceImpl(productDao, catalogDao);
    }

    @Bean
    public CartService cartService(CartDao cartDao, ProductDao productDao, UserDao userDao) {
        return new CartServiceImpl(cartDao, productDao, userDao);
    }

    @Bean
    public OrderService orderService(OrderDao orderDao, CartDao cartDao, ProductDao productDao) {
        return new OrderServiceImpl(orderDao, cartDao, productDao);
    }

    /*
     * Controller beans (optional if you use @Controller on classes and component-scan)
     */
    @Bean
    public com.yash.pcms.controller.AuthController authController(UserService userService) {
        return new com.yash.pcms.controller.AuthController(userService);
    }

    @Bean
    public com.yash.pcms.controller.AdminController adminController(ProductService productService, CatalogService catalogService) {
        return new com.yash.pcms.controller.AdminController(productService, catalogService);
    }

    @Bean
    public com.yash.pcms.controller.UserController userController(ProductService productService) {
        return new com.yash.pcms.controller.UserController(productService);
    }

    @Bean
    public com.yash.pcms.controller.CartController cartController(CartService cartService, ProductService productService) {
        return new com.yash.pcms.controller.CartController(cartService, productService);
    }

    @Bean
    public com.yash.pcms.controller.OrderController orderController(OrderService orderService) {
        return new com.yash.pcms.controller.OrderController(orderService);
    }

    /*
     * Global exception handler
     */
    @Bean
    public HandlerExceptionResolver globalExceptionHandler() {
        return new GlobalExceptionHandler();
    }
}
