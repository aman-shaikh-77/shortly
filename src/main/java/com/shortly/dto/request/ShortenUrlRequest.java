package com.shortly.dto.request;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.time.Instant;

/**
 * Request payload for creating a shortened URL.
 * {@code customAlias} and {@code expiresAt} are optional (pass {@code null} or omit when unused).
 */
public record ShortenUrlRequest(
        @NotBlank(message = "Original URL is required")
        @Size(max = 2048, message = "Original URL must not exceed 2048 characters")
        String originalUrl,

        @Size(min = 3, max = 50, message = "Custom alias must be between 3 and 50 characters")
        @Pattern(
                regexp = "^[a-zA-Z0-9_-]+$",
                message = "Custom alias can only contain letters, numbers, hyphens, and underscores"
        )
        String customAlias,

        @Future(message = "Expiration timestamp must be in the future")
        Instant expiresAt
) {
}
