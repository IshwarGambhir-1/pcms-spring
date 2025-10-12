package com.yash.pcms.config;

import java.util.Properties;

import javax.sql.DataSource;

import org.hibernate.SessionFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.support.PropertySourcesPlaceholderConfigurer;
import org.springframework.core.env.Environment;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.orm.hibernate5.HibernateTransactionManager;
import org.springframework.orm.hibernate5.LocalSessionFactoryBean;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import com.yash.pcms.model.Catalog;
import com.yash.pcms.model.Cart;
import com.yash.pcms.model.CartItem;
import com.yash.pcms.model.Order;
import com.yash.pcms.model.OrderItem;
import com.yash.pcms.model.Product;
import com.yash.pcms.model.User;

/**
 * Configuration class for setting up Hibernate and database connectivity.
 * Loads properties from db.properties and configures session factory and transaction manager.
 * 
 * @author Ishwar G
 */
@Configuration
@PropertySource("classpath:db.properties")
@EnableTransactionManagement
public class HibernateConfig {

    private static final Logger logger = LoggerFactory.getLogger(HibernateConfig.class);

    /**
     * Bean for resolving ${...} placeholders in property files.
     * 
     * @return PropertySourcesPlaceholderConfigurer instance
     */
    @Bean
    public static PropertySourcesPlaceholderConfigurer propertySourcesPlaceholderConfigurer() {
        logger.debug("Initializing PropertySourcesPlaceholderConfigurer");
        return new PropertySourcesPlaceholderConfigurer();
    }

    @Autowired
    private Environment env;

    /**
     * Configures the DataSource bean using properties from db.properties.
     * 
     * @return configured DataSource
     */
    @Bean
    public DataSource dataSource() {
        logger.info("Setting up DataSource with JDBC properties");
        DriverManagerDataSource ds = new DriverManagerDataSource();
        ds.setDriverClassName(env.getProperty("jdbc.driverClassName", "com.mysql.cj.jdbc.Driver"));
        ds.setUrl(env.getProperty("jdbc.url"));
        ds.setUsername(env.getProperty("jdbc.username"));
        ds.setPassword(env.getProperty("jdbc.password"));
        return ds;
    }

    /**
     * Configures the Hibernate SessionFactory bean.
     * Registers annotated entity classes and sets Hibernate properties.
     * 
     * @param dataSource the configured DataSource
     * @return LocalSessionFactoryBean instance
     */
    @Bean
    public LocalSessionFactoryBean sessionFactory(DataSource dataSource) {
        logger.info("Creating LocalSessionFactoryBean");
        LocalSessionFactoryBean sf = new LocalSessionFactoryBean();
        sf.setDataSource(dataSource);
        sf.setAnnotatedClasses(
            User.class, Product.class, Catalog.class, Cart.class,
            Order.class, CartItem.class, OrderItem.class
        );

        Properties props = new Properties();
        props.put("hibernate.dialect", env.getProperty("hibernate.dialect", "org.hibernate.dialect.MySQL8Dialect"));
        props.put("hibernate.show_sql", env.getProperty("hibernate.show_sql", "true"));
        props.put("hibernate.hbm2ddl.auto", env.getProperty("hibernate.hbm2ddl.auto", "update"));
        props.put("hibernate.format_sql", env.getProperty("hibernate.format_sql", "true"));
        sf.setHibernateProperties(props);

        return sf;
    }

    /**
     * Configures the HibernateTransactionManager bean.
     * 
     * @param sessionFactory the Hibernate SessionFactory
     * @return HibernateTransactionManager instance
     */
    @Bean
    public HibernateTransactionManager transactionManager(SessionFactory sessionFactory) {
        logger.info("Initializing HibernateTransactionManager");
        HibernateTransactionManager tm = new HibernateTransactionManager();
        tm.setSessionFactory(sessionFactory);
        return tm;
    }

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
}
