package com.review.dto;


public record ReviewResult<T>(T result) {

    public static <T> ReviewResult<T> of(T result) {
        return new ReviewResult<>(result);
    }
}
