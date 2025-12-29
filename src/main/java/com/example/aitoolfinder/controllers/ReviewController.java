package com.example.aitoolfinder.controllers;

import com.example.aitoolfinder.Repository.ReviewRepository;
import com.example.aitoolfinder.models.Review;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/reviews")
public class ReviewController {

    @Autowired
    private ReviewRepository reviewRepo;

    @PostMapping
    public Review submitReview(@RequestBody Review review) {

        review.setId(null); // ✅ FORCE INSERT
        review.setStatus("Pending");

        return reviewRepo.save(review);
    }

}

