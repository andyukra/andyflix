package com.andy.movies_service.service.impl;

import com.andy.movies_service.dto.ReviewReqDto;
import com.andy.movies_service.dto.ReviewResDto;
import com.andy.movies_service.dto.UserDto;
import com.andy.movies_service.entity.Movie;
import com.andy.movies_service.entity.Review;
import com.andy.movies_service.entity.User;
import com.andy.movies_service.exception.ResourceNotFoundException;
import com.andy.movies_service.repository.MoviesRepository;
import com.andy.movies_service.repository.ReviewsRepository;
import com.andy.movies_service.repository.UserRepository;
import com.andy.movies_service.service.ReviewsService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ReviewsServiceImpl implements ReviewsService {

    private  final ReviewsRepository reviewsRepository;
    private final MoviesRepository moviesRepository;
    private final UserRepository userRepository;

    @Override
    @Transactional
    public void add(ReviewReqDto review) {
        //FIND MOVIE AND USER FROM DB
        Movie findedMovie = moviesRepository.findById(review.movieId())
                .orElseThrow(() -> new ResourceNotFoundException("No hay movie con la id ingresada"));
        User findedUser = userRepository.findById(review.userId())
                .orElseThrow(() -> new ResourceNotFoundException("No hay usuario con la id ingresada"));
        //CREATE REVIEW OBJECT
        Review newReview = Review.builder()
                .comment(review.comment())
                .score(review.score())
                .movie(findedMovie)
                .user(findedUser)
                .build();
        //PERSIST REVIEW
        reviewsRepository.save(newReview);
    }

    @Override
    @Transactional
    public Set<ReviewResDto> getReviewsByMovieId(Long id) {
        return reviewsRepository.findByMovie_Id(id)
                .stream()
                .map(review -> {
                    User user = userRepository.findById(review.getUser().getId())
                            .orElseThrow(() -> new ResourceNotFoundException("Usuario de review no encontrado"));
                    UserDto reviewUser = new UserDto(
                            user.getId(),
                            user.getUsername(),
                            user.getEmail(),
                            user.getRole()
                    );
                    return new ReviewResDto(
                            review.getId(),
                            review.getComment(),
                            review.getScore(),
                            reviewUser
                    );
                })
                .collect(Collectors.toSet());

    }


}
