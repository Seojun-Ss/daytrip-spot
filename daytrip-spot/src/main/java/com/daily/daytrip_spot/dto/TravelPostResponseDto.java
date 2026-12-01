package com.daily.daytrip_spot.dto;

import com.daily.daytrip_spot.domain.Review;
import com.daily.daytrip_spot.domain.TransportType;
import com.daily.daytrip_spot.domain.TravelPost;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
public class TravelPostResponseDto {
    private final Long id;
    private final String title;
    private final String region;
    private final TransportType transportType;
    private final String content;
    private final double averageRating;
    private final int reviewCount;
    private final LocalDateTime createdAt;

    public TravelPostResponseDto(TravelPost entity) {
        this.id = entity.getId();
        this.title = entity.getTitle();
        this.region = entity.getRegion();
        this.transportType = entity.getTransportType();
        this.content = entity.getContent();

        List<Review> reviews = entity.getReviews();
        this.reviewCount = reviews.size();
        this.averageRating = reviews.isEmpty()
                ? 0.0
                : Math.round(reviews.stream().mapToInt(Review::getRating).average().orElse(0.0) * 10) / 10.0;

        this.createdAt = entity.getCreatedAt();
    }
}