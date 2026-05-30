package com.andy.movies_service.dto;

public record ReviewResDto(
        Long id,
        String comment,
        Short score,
        UserDto user
) {
}
