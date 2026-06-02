package com.andy.movies_service.service;

import com.andy.movies_service.dto.MovieDtoReq;
import com.andy.movies_service.dto.MovieDtoRes;
import com.andy.movies_service.entity.Movie;
import com.andy.movies_service.entity.enums.Genre;
import com.andy.movies_service.repository.MoviesRepository;
import com.andy.movies_service.service.impl.MovieServiceImpl;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class MovieServiceImplTest {

    @Mock
    private MoviesRepository moviesRepository;

    @InjectMocks
    private MovieServiceImpl movieService;

    @Test
    void getAll_shouldReturnSetOfMovieDtoRes_whenMoviesExists() {
        //ARRANGE
        LocalDate LD = LocalDate.of(2025, 5, 5);
        Movie mov = Movie.builder()
                .id(1L)
                .title("title").description("desc").rating((short) 4).image("https://image.jpg").genre(Genre.FANTASIA).releaseDate(LD).build();
        when(moviesRepository.findAll()).thenReturn(List.of(mov));
        //ACT
        Set<MovieDtoRes> result = movieService.getAll();
        //ASSERT
        Assertions.assertNotNull(result);
        Assertions.assertEquals(1, result.size());
        verify(moviesRepository, times(1)).findAll();
        //mapping verify
        MovieDtoRes dto = result.iterator().next();
        Assertions.assertEquals(mov.getId(), dto.id());
        Assertions.assertEquals(mov.getTitle(), dto.title());
        Assertions.assertEquals(mov.getDescription(), dto.description());
        Assertions.assertEquals(mov.getRating(), dto.rating());
        Assertions.assertEquals(mov.getImage(), dto.image());
        Assertions.assertEquals(mov.getGenre(), dto.genre());
        Assertions.assertEquals(mov.getReleaseDate(), dto.release());
    }

    @Test
    void getById_shouldReturnMovieDtoRes_whenMovieExists() {
        //ARRANGE
        LocalDate LD = LocalDate.of(2025, 5, 5);
        Movie mov = Movie.builder()
                .id(1L)
                .title("title").description("desc").rating((short) 4).image("https://image.jpg").genre(Genre.FANTASIA).releaseDate(LD).build();
        when(moviesRepository.findById(1L)).thenReturn(Optional.of(mov));
        //ACT
        MovieDtoRes result = movieService.getById(1L);
        //ASSERT
        verify(moviesRepository, times(1)).findById(1L);
        Assertions.assertNotNull(result);
        //mapping verify
        Assertions.assertEquals(mov.getId(), result.id());
        Assertions.assertEquals(mov.getTitle(), result.title());
        Assertions.assertEquals(mov.getDescription(), result.description());
        Assertions.assertEquals(mov.getRating(), result.rating());
        Assertions.assertEquals(mov.getImage(), result.image());
        Assertions.assertEquals(mov.getGenre(), result.genre());
        Assertions.assertEquals(mov.getReleaseDate(), result.release());
    }

    @Test
    void add_shouldHaveCorrectData_whenCaptureMovie() {
        //ARRANGE
        LocalDate LD = LocalDate.of(2025, 5, 5);
        MovieDtoReq dto = new MovieDtoReq(
                "mov1", "desc1", "https://image1.jpg",
                LD, Genre.DOCUMENTAL, (short) 4
        );
        ArgumentCaptor<Movie> movieCaptor = ArgumentCaptor.forClass(Movie.class);
        when(moviesRepository.save(any(Movie.class))).thenReturn(new Movie());
        //ACT
        movieService.add(dto);
        //ASSERT
        verify(moviesRepository, times(1)).save(movieCaptor.capture());
        Movie capturedMov = movieCaptor.getValue();
        Assertions.assertEquals(dto.title(), capturedMov.getTitle());
        Assertions.assertEquals(dto.description(), capturedMov.getDescription());
        Assertions.assertEquals(dto.rating(), capturedMov.getRating());
        Assertions.assertEquals(dto.genre(), capturedMov.getGenre());
        Assertions.assertEquals(dto.image(), capturedMov.getImage());
        Assertions.assertEquals(dto.release(), capturedMov.getReleaseDate());
    }

    @Test
    void update_shouldHaveCorrectData_whenCaptureMovie() {
        //ARRANGE
        LocalDate LD = LocalDate.of(2025, 5, 5);
        MovieDtoReq dto = new MovieDtoReq(
                "mov1", "desc1", "https://image1.jpg",
                LD, Genre.DOCUMENTAL, (short) 4
        );
        Movie mockMovie = new Movie();
        ArgumentCaptor<Movie> movieCaptor = ArgumentCaptor.forClass(Movie.class);
        when(moviesRepository.save(any(Movie.class))).thenAnswer(invocation -> invocation.getArgument(0));
        when(moviesRepository.findById(anyLong())).thenReturn(Optional.of(mockMovie));
        //ACT
        movieService.update(1L, dto);
        //ASSERT
        verify(moviesRepository, times(1)).save(movieCaptor.capture());
        Movie capturedMov = movieCaptor.getValue();
        //verify setters
        Assertions.assertEquals(dto.title(), capturedMov.getTitle());
        Assertions.assertEquals(dto.description(), capturedMov.getDescription());
        Assertions.assertEquals(dto.release(), capturedMov.getReleaseDate());
        Assertions.assertEquals(dto.genre(), capturedMov.getGenre());
        Assertions.assertEquals(dto.image(), capturedMov.getImage());
        Assertions.assertEquals(dto.rating(), capturedMov.getRating());
    }

    @Test
    void delete_shouldCallDeleteFc1Time_whenMethodIsExecuted() {
        //ACT
        movieService.delete(1L);
        //ASSERT
        verify(moviesRepository, times(1)).deleteById(anyLong());
    }
}