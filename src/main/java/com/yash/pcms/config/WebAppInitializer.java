package com.yash.pcms.config;

import javax.servlet.Filter;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.filter.CharacterEncodingFilter;
import org.springframework.web.servlet.support.AbstractAnnotationConfigDispatcherServletInitializer;

/**
 * Web application initializer for configuring the DispatcherServlet and application context.
 * This class replaces the traditional web.xml configuration.
 * 
 * @author Ishwar G
 */
public class WebAppInitializer extends AbstractAnnotationConfigDispatcherServletInitializer {

    private static final Logger logger = LoggerFactory.getLogger(WebAppInitializer.class);

    /**
     * Specifies the root configuration classes for the application context.
     * 
     * @return array of root config classes
     */
    @Override
    protected Class<?>[] getRootConfigClasses() {
        logger.debug("Registering root configuration classes");
        return new Class<?>[] { HibernateConfig.class, WebMvcConfig.class };
    }

    /**
     * Specifies the servlet-specific configuration classes.
     * Returning null since all configuration is handled in root context.
     * 
     * @return null
     */
    @Override
    protected Class<?>[] getServletConfigClasses() {
        logger.debug("No servlet-specific configuration classes defined");
        return null;
    }

    /**
     * Maps the DispatcherServlet to the root path ("/").
     * 
     * @return array of servlet mappings
     */
    @Override
    protected String[] getServletMappings() {
        logger.debug("Mapping DispatcherServlet to '/'");
        return new String[] { "/" };
    }

    /**
     * Registers servlet filters, including a UTF-8 character encoding filter.
     * 
     * @return array of servlet filters
     */
    @Override
    protected Filter[] getServletFilters() {
        logger.debug("Adding UTF-8 CharacterEncodingFilter");
        CharacterEncodingFilter encodingFilter = new CharacterEncodingFilter();
        encodingFilter.setEncoding("UTF-8");
        encodingFilter.setForceEncoding(true);
        return new Filter[] { encodingFilter };
    }
}
