package com.andy.movies_service.service;

import com.andy.movies_service.dto.ReviewReqDto;
import com.andy.movies_service.dto.ReviewResDto;

import java.util.Set;

public interface ReviewsService {
    void add(ReviewReqDto review);
    Set<ReviewResDto> getReviewsByMovieId(Long id);
}
