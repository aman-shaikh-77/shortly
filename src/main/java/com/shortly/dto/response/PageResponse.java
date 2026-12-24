package com.shortly.dto.response;

import java.util.List;

/**
 * Stable pagination wrapper returned by list endpoints instead of serializing Spring's {@code PageImpl} directly.
 */
public record PageResponse<T>(
        List<T> content,
        int page,
        int size,
        long totalElements,
        int totalPages,
        boolean last
) {
}
