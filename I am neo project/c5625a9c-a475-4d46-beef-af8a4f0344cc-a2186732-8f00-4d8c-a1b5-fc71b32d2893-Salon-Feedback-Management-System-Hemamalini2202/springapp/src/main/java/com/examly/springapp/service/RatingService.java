package com.examly.springapp.service;

import com.examly.springapp.model.Rating;
import java.util.List;
import java.util.Optional;

public interface RatingService {
    Rating saveRating(Rating rating);
    List<Rating> getAllRatings();
    Optional<Rating> getRatingById(Long ratingId);
}
