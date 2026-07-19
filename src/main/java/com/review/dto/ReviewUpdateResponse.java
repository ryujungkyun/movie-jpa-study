package com.review.dto;

import com.review.entity.Review;

public record ReviewUpdateResponse(
        Long id,
        String content
) {

    public static ReviewUpdateResponse from(Review review) {
        return new ReviewUpdateResponse(
                review.getId(),
                review.getContent()
        );
    }
}