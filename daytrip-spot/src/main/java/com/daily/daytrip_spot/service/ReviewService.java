package com.daily.daytrip_spot.service;

import com.daily.daytrip_spot.domain.Review;
import com.daily.daytrip_spot.domain.TravelPost;
import com.daily.daytrip_spot.dto.ReviewRequestDto;
import com.daily.daytrip_spot.dto.ReviewResponseDto;
import com.daily.daytrip_spot.repository.ReviewRepository;
import com.daily.daytrip_spot.repository.TravelPostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ReviewService {

    private final ReviewRepository reviewRepository;
    private final TravelPostRepository travelPostRepository;

    @Transactional
    public Long create(Long postId, ReviewRequestDto requestDto) {
        TravelPost post = travelPostRepository.findById(postId)
                .orElseThrow(() -> new IllegalArgumentException("해당 게시글이 존재하지 않습니다. id=" + postId));
        return reviewRepository.save(requestDto.toEntity(post)).getId();
    }

    public List<ReviewResponseDto> findByPostId(Long postId) {
        return reviewRepository.findByTravelPostIdOrderByCreatedAtDesc(postId).stream()
                .map(ReviewResponseDto::new)
                .toList();
    }

    public List<ReviewResponseDto> findAll() {
        return reviewRepository.findAllByOrderByCreatedAtDesc().stream()
                .map(ReviewResponseDto::new)
                .toList();
    }

    @Transactional
    public void delete(Long reviewId) {
        Review review = reviewRepository.findById(reviewId)
                .orElseThrow(() -> new IllegalArgumentException("해당 후기가 존재하지 않습니다. id=" + reviewId));
        reviewRepository.delete(review);
    }
}