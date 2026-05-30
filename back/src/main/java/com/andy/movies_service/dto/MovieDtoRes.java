package com.andy.movies_service.dto;

import com.andy.movies_service.entity.enums.Genre;

import java.time.LocalDate;

public record MovieDtoRes(
        Long id,
        String title,
        String description,
        LocalDate release,
        Genre genre,
        String image,
        Short rating
) {
}
