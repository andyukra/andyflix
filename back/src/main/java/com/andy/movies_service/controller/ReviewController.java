package com.andy.movies_service.controller;

import com.andy.movies_service.dto.ReviewReqDto;
import com.andy.movies_service.service.ReviewsService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/reviews")
@RequiredArgsConstructor
public class ReviewController {

    private final ReviewsService reviewsService;

    @PostMapping
    @PreAuthorize("hasAnyAuthority('USER', 'ADMINISTRATOR','MODERATOR', 'OWNER') && #review.userId == principal.id")
    public ResponseEntity<?> add(@RequestBody @Valid ReviewReqDto review) {
        reviewsService.add(review);

        return ResponseEntity.noContent().build();
    }
}
