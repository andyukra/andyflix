package com.andy.movies_service.repository;

import com.andy.movies_service.entity.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Set;

@Repository
public interface ReviewsRepository extends JpaRepository<Review, Long> {
    Set<Review> findByMovie_Id(Long id);
}
