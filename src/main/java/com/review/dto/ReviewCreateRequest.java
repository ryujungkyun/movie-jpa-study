package com.review.dto;

import jakarta.validation.constraints.NotBlank;

public record ReviewCreateRequest(
        @NotBlank String content
) {
}
