package com.shortly.dto.response;

import java.time.Instant;

/**
 * Public API representation of a shortened URL.
 * Decouples API responses from the internal JPA entity.
 */
public record ShortUrlResponse(
        Long id,
        String shortCode,
        String shortUrl,
        String originalUrl,
        boolean customAlias,
        long clickCount,
        boolean active,
        Instant createdAt,
        Instant updatedAt,
        Instant expiresAt
) {
}
