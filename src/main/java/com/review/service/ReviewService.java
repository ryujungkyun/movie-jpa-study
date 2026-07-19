package com.review.service;

import com.movie.entity.Movie;
import com.movie.exception.MovieNotFoundException;
import com.movie.repository.MovieRepository;
import com.review.dto.*;
import com.review.entity.Review;
import com.review.exception.ReviewNotFoundException;
import com.review.repository.ReviewRepository;
import lombok.Builder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Builder
@Service
@Transactional
@RequiredArgsConstructor
public class ReviewService {

    private final ReviewRepository reviewRepository;
    private final MovieRepository movieRepository;

    public ReviewCreateResponse create(Long movieId, ReviewCreateRequest request) {
        Movie movie = movieRepository.findById(movieId).orElseThrow(
                () -> new MovieNotFoundException("없는 영화 입니다"));

        Review review = Review.create(request.content(), movie);

        //굳이 받을 필요가 없었따 review랑 같았으니
        /*Review save =*/  reviewRepository.save(review);
        return ReviewCreateResponse.from(review.getId(), review.getContent());
    }

    @Transactional(readOnly = true)
    public ReviewResult<List<ReviewGetResponse>> getAll(Long movieId) {
        Movie movie = movieRepository.findById(movieId).orElseThrow(
                () -> new MovieNotFoundException("없는 영화 입니다"));
        List<ReviewGetResponse> reviewResponses = reviewRepository.findByMovie(movie).stream()
                .map(review -> ReviewGetResponse.from(review.getId(), review.getContent()))
                .toList();
        return ReviewResult.of(reviewResponses);
    }

    @Transactional
    public ReviewUpdateResponse update(Long reviewId, ReviewUpdateRequest request) {
        Review review = reviewRepository.findById(reviewId)
                .orElseThrow(() -> new ReviewNotFoundException("리뷰가 존재하지 않습니다."));

        review.update(request.content());
        return ReviewUpdateResponse.from(review);
    }
    public void deleteAllByMovie(Long movieId) {
        Movie movie = movieRepository.findById(movieId).orElseThrow(
                () -> new MovieNotFoundException("없는 영화 입니다"));
        reviewRepository.deleteByMovie(movie);
    }
}
