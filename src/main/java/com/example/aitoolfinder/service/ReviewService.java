package com.example.aitoolfinder.service;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.aitoolfinder.models.Review;
import com.example.aitoolfinder.models.Tool;
import com.example.aitoolfinder.Repository.ReviewRepository;
import com.example.aitoolfinder.Repository.ToolRepository;

@Service
public class ReviewService {

    @Autowired
    private ReviewRepository reviewRepo;

    @Autowired
    private ToolRepository toolRepo;

    // ✅ THIS IS THE RIGHT PLACE
    public void updateAverageRating(Long toolId) {

        List<Review> approvedReviews =
                reviewRepo.findByToolIdAndStatus(toolId, "Approved");

        double avg = approvedReviews.stream()
                .mapToInt(Review::getRating)
                .average()
                .orElse(0);

        Tool tool = toolRepo.findById(toolId).get();
        tool.setAverageRating(avg);
        toolRepo.save(tool);
    }
}

