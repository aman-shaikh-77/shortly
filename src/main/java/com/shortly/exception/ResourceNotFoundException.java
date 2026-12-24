package com.shortly.exception;

/**
 * Thrown when a requested resource (such as a short code) does not exist.
 * Mapped to HTTP 404 Not Found.
 */
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }
}
