package com.examly.springapp.service;

import com.examly.springapp.model.Rating;
import com.examly.springapp.repository.RatingRepo;
import com.examly.springapp.service.RatingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RatingServiceImpl implements RatingService {

    @Autowired
    private RatingRepo ratingRepo;

    public Rating saveRating(Rating rating) {
        return ratingRepo.save(rating);
    }

    public List<Rating> getAllRatings() {
        return ratingRepo.findAll();
    }

    public Optional<Rating> getRatingById(Long ratingId) {
        return ratingRepo.findById(ratingId);
    }
}
