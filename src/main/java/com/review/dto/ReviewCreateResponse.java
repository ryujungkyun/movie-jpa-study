package com.review.dto;

import lombok.Builder;

@Builder
public record ReviewCreateResponse(
Long reviewId, String content
) {
    public static ReviewCreateResponse from(Long id, String content) {
        return new ReviewCreateResponse(id, content);
    }
}
