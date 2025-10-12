package com.yash.pcms.exception;

import java.util.Locale;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.web.servlet.HandlerExceptionResolver;
import org.springframework.web.servlet.ModelAndView;

/**
 * Global exception handler that intercepts unhandled exceptions
 * and forwards them to a custom error view.
 * 
 * @author Ishwar G
 */
public class GlobalExceptionHandler implements HandlerExceptionResolver {

    /**
     * Resolves any uncaught exception and prepares a ModelAndView
     * with error details to be rendered on a global error page.
     * 
     * @param request the current HTTP request
     * @param response the current HTTP response
     * @param handler the executed handler (or null if none)
     * @param ex the exception that was thrown
     * @return a ModelAndView pointing to the error page
     */
    @Override
    public ModelAndView resolveException(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) {
        ModelAndView mv = new ModelAndView();
        mv.addObject("exceptionMessage", ex.getMessage());
        mv.addObject("path", request.getRequestURI());
        mv.setViewName("error/globalError");
        return mv;
    }
}
