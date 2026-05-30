package com.andy.movies_service.repository;

import com.andy.movies_service.entity.Movie;
import com.andy.movies_service.entity.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.Set;

@Repository
public interface MoviesRepository extends JpaRepository<Movie, Long> {
}
