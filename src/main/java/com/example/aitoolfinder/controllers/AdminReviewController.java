package com.example.aitoolfinder.controllers;

import com.example.aitoolfinder.Repository.ReviewRepository;
import com.example.aitoolfinder.Repository.ToolRepository;
import com.example.aitoolfinder.models.Review;
import com.example.aitoolfinder.models.Tool;
import com.example.aitoolfinder.service.ReviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
public class AdminReviewController {

    @Autowired
    private ReviewRepository reviewRepo;

    @Autowired
    private ToolRepository toolRepo; // ✅ correct repo for Tool

    @Autowired
    private ReviewService reviewService;

    // ✅ ADMIN: ADD TOOL
    @PostMapping("/tools")
    public Tool addTool(@RequestBody Tool tool) {
        tool.setAverageRating(0); // good practice
        return toolRepo.save(tool);
    }

    @GetMapping("/reviews/pending")
    public List<Review> getPendingReviews() {
        return reviewRepo.findByStatus("Pending");
    }

    // ✅ ADMIN: APPROVE REVIEW
    @PutMapping("/reviews/{id}/approve")
    public void approveReview(@PathVariable Long id) {

        Review review = reviewRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Review not found"));

        review.setStatus("Approved");
        reviewRepo.save(review);

        // ✅ business logic in service
        reviewService.updateAverageRating(review.getToolId());
    }

    // ✅ ADMIN: REJECT REVIEW
    @PutMapping("/reviews/{id}/reject")
    public void rejectReview(@PathVariable Long id) {

        Review review = reviewRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Review not found"));

        review.setStatus("Rejected");
        reviewRepo.save(review);
    }
}



