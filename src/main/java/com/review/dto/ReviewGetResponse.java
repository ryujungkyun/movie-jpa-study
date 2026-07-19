package com.review.dto;

public record ReviewGetResponse(
        Long id, String content
) {

    public static ReviewGetResponse from(Long id, String content) {
        return new ReviewGetResponse(id, content);
    }
}
