package com.shortly.exception;

/**
 * Thrown when a submitted URL fails format or scheme validation (only http/https are allowed).
 * Mapped to HTTP 400 Bad Request.
 */
public class InvalidUrlException extends RuntimeException {

    public InvalidUrlException(String message) {
        super(message);
    }
}
