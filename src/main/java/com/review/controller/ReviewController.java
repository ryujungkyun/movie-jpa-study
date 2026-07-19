package com.review.controller;

import com.review.dto.*;
import com.review.service.ReviewService;
import jakarta.validation.Valid;
import lombok.Builder;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Builder
@RestController
@RequestMapping("/movies")
@RequiredArgsConstructor
public class ReviewController {

    private final ReviewService reviewService;

    @PostMapping("/{movieId}/reviews")
    public ResponseEntity<ReviewCreateResponse> create(@PathVariable Long movieId,
                                                       @Valid @RequestBody ReviewCreateRequest request) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(reviewService.create(movieId, request));
    }

    @GetMapping("/{movieId}/reviews")
    public ReviewResult<List<ReviewGetResponse>> getAll(@PathVariable Long movieId) {
        return reviewService.getAll(movieId);
    }

    @PutMapping("/{reviewId}")
    public ResponseEntity<ReviewUpdateResponse> update(
            @PathVariable Long reviewId,
            @Valid @RequestBody ReviewUpdateRequest request) {

        return ResponseEntity.ok(reviewService.update(reviewId, request));
    }

    @DeleteMapping("/{movieId}/reviews")
    public ResponseEntity<Void> delete(@PathVariable Long movieId) {
        reviewService.deleteAllByMovie(movieId);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
