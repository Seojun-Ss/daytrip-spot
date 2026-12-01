package com.daily.daytrip_spot.controller;

import com.daily.daytrip_spot.dto.ReviewRequestDto;
import com.daily.daytrip_spot.dto.ReviewResponseDto;
import com.daily.daytrip_spot.service.ReviewService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class ReviewApiController {

    private final ReviewService reviewService;

    @PostMapping("/posts/{postId}/reviews")
    public ResponseEntity<Long> create(
            @PathVariable("postId") Long postId,
            @RequestBody ReviewRequestDto requestDto) {
        return ResponseEntity.ok(reviewService.create(postId, requestDto));
    }

    @GetMapping("/posts/{postId}/reviews")
    public ResponseEntity<List<ReviewResponseDto>> findByPostId(@PathVariable("postId") Long postId) {
        return ResponseEntity.ok(reviewService.findByPostId(postId));
    }

    @GetMapping("/reviews")
    public ResponseEntity<List<ReviewResponseDto>> findAll() {
        return ResponseEntity.ok(reviewService.findAll());
    }

    @DeleteMapping("/reviews/{reviewId}")
    public ResponseEntity<Void> delete(@PathVariable("reviewId") Long reviewId) {
        reviewService.delete(reviewId);
        return ResponseEntity.noContent().build();
    }
}