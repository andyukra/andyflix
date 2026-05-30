package com.andy.movies_service.controller;

import com.andy.movies_service.dto.MovieDtoReq;
import com.andy.movies_service.dto.MovieDtoRes;
import com.andy.movies_service.dto.ReviewResDto;
import com.andy.movies_service.service.MoviesService;
import com.andy.movies_service.service.ReviewsService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.Set;

@RestController
@RequestMapping("/movies")
@RequiredArgsConstructor
public class MovieController {

    private final MoviesService moviesService;
    private final ReviewsService reviewsService;

    //--------------------------------- R E A D E R S -------------------------------------
    @GetMapping
    public ResponseEntity<Set<MovieDtoRes>> getAll() {
        Set<MovieDtoRes> movies = moviesService.getAll();

        return ResponseEntity.ok(movies);
    }

    @GetMapping("/{id}")
    public ResponseEntity<MovieDtoRes> getById(@PathVariable Long id) {
        MovieDtoRes movie = moviesService.getById(id);

        return ResponseEntity.ok(movie);
    }

    @GetMapping("/{id}/reviews")
    public ResponseEntity<Set<ReviewResDto>> getReview(@PathVariable Long id) {
        Set<ReviewResDto> reviews =  reviewsService.getReviewsByMovieId(id);

        return ResponseEntity.ok(reviews);
    }
    //--------------------------------- W R I T T E R S -------------------------------------
    @PostMapping
    @PreAuthorize("hasAuthority('OWNER')")
    public ResponseEntity<URI> add(@RequestBody @Valid MovieDtoReq movie) {
        Long id = moviesService.add(movie);
        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(id)
                .toUri();

        return ResponseEntity.created(location).build();
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('OWNER')")
    public ResponseEntity<Void> update(@RequestBody @Valid MovieDtoReq movie, @PathVariable Long id) {
        moviesService.update(id, movie);

        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('OWNER')")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        moviesService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
