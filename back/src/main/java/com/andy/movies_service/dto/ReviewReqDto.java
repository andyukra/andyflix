package com.andy.movies_service.dto;

public record ReviewReqDto(
    String comment,
    Short score,
    Long userId,
    Long movieId
) {
}
