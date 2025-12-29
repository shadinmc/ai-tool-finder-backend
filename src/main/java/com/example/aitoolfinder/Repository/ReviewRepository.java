package com.example.aitoolfinder.Repository;


import com.example.aitoolfinder.models.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ReviewRepository extends JpaRepository<Review, Long> {

    List<Review> findByToolIdAndStatus(Long toolId, String status);

    List<Review> findByStatus(String status);
}

