package com.shortly.dto.request;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.Instant;

/**
 * Request payload for updating an existing shortened URL.
 * {@code active} uses boxed {@link Boolean} so omitting it leaves the current status unchanged.
 */
public record UpdateUrlRequest(
        @NotBlank(message = "Original URL is required")
        @Size(max = 2048, message = "Original URL must not exceed 2048 characters")
        String originalUrl,

        @Future(message = "Expiration timestamp must be in the future")
        Instant expiresAt,

        Boolean active
) {
}
