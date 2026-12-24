package com.shortly.exception;

/**
 * Thrown when a visitor tries to access a shortened URL whose expiration timestamp has passed.
 * Mapped to HTTP 410 Gone.
 */
public class UrlExpiredException extends RuntimeException {

    public UrlExpiredException(String message) {
        super(message);
    }
}
