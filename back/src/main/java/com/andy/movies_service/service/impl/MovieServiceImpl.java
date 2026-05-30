package com.andy.movies_service.service.impl;

import com.andy.movies_service.dto.*;
import com.andy.movies_service.entity.Movie;
import com.andy.movies_service.entity.User;
import com.andy.movies_service.exception.ResourceNotFoundException;
import com.andy.movies_service.repository.MoviesRepository;
import com.andy.movies_service.repository.UserRepository;
import com.andy.movies_service.service.MoviesService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MovieServiceImpl implements MoviesService {

    private final MoviesRepository moviesRepository;
    private final UserRepository userRepository;

    @Override
    public Set<MovieDtoRes> getAll() {
        return moviesRepository.findAll()
                .stream()
                .map(movie ->
                        {
                            return new MovieDtoRes(
                                    movie.getId(),
                                    movie.getTitle(),
                                    movie.getDescription(),
                                    movie.getReleaseDate(),
                                    movie.getGenre(),
                                    movie.getImage(),
                                    movie.getRating()
                            );
                        }
                )
                .collect(Collectors.toSet());
    }

    @Override
    public MovieDtoRes getById(Long id) {
        Movie movie = moviesRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("No se encontró la pelicula"));
        return new MovieDtoRes(
                movie.getId(),
                movie.getTitle(),
                movie.getDescription(),
                movie.getReleaseDate(),
                movie.getGenre(),
                movie.getImage(),
                movie.getRating()
        );
    }

    @Override
    public Long add(MovieDtoReq movie) {
        //MAP DTO TO MOVIE OBJ
        Movie newMovie = Movie.builder()
                .title(movie.title())
                .description(movie.description())
                .releaseDate(movie.release())
                .image(movie.image())
                .genre(movie.genre())
                .rating(movie.rating())
                .build();

        Movie savedMovie = moviesRepository.save(newMovie);
        return savedMovie.getId();
    }

    @Override
    public void update(Long id, MovieDtoReq movie) {
        Movie findedMovie = moviesRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Movie no encontrada"));

        findedMovie.setTitle(movie.title());
        findedMovie.setDescription(movie.description());
        findedMovie.setReleaseDate(movie.release());
        findedMovie.setGenre(movie.genre());
        findedMovie.setImage(movie.image());
        findedMovie.setRating(movie.rating());

        moviesRepository.save(findedMovie);
    }

    @Override
    public void delete(Long id) {
        moviesRepository.deleteById(id);
    }
}
