package com.andy.movies_service.service;

import com.andy.movies_service.dto.MovieDtoReq;
import com.andy.movies_service.dto.MovieDtoRes;

import java.util.Set;

public interface MoviesService {
    Set<MovieDtoRes> getAll();
    MovieDtoRes getById(Long id);
    Long add(MovieDtoReq movie);
    void update(Long id, MovieDtoReq movie);
    void delete(Long id);
}
