package com.daily.daytrip_spot.repository;

import com.daily.daytrip_spot.domain.Review;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReviewRepository extends JpaRepository<Review, Long> {
    List<Review> findByTravelPostIdOrderByCreatedAtDesc(Long travelPostId);
    List<Review> findAllByOrderByCreatedAtDesc();
}