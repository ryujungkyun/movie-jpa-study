package com.review.entity;

import com.movie.entity.Movie;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Entity
@Table(name = "reviews")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Review {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String content;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "movie_id")
    private Movie movie;

    @Builder
    public Review(Long id, String content, Movie movie) {
        this.id = id;
        this.content = content;
        this.movie = movie;
    }

    public static Review create(String content, Movie movie) {
        return Review.builder()
                .content(content)
                .movie(movie)
                .build();
    }

    public void update(String content) {
        this.content = content;
    }
}