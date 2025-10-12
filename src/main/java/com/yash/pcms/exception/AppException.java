package com.yash.pcms.exception;

/**
 * Custom application-level exception used to wrap runtime errors
 * with meaningful messages and optional cause.
 * 
 * @author Ishwar G
 */
public class AppException extends RuntimeException {

    /**
     * Constructs a new AppException with the specified detail message.
     * 
     * @param message the detail message
     */
    public AppException(String message) {
        super(message);
    }

    /**
     * Constructs a new AppException with the specified detail message and cause.
     * 
     * @param message the detail message
     * @param t the cause of the exception
     */
    public AppException(String message, Throwable t) {
        super(message, t);
    }
}
