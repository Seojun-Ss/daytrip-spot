package com.daily.daytrip_spot.dto;

import com.daily.daytrip_spot.domain.Review;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public class ReviewResponseDto {
    private final Long id;
    private final Long postId;
    private final String postTitle;
    private final Integer rating;
    private final String comment;
    private final LocalDateTime createdAt;

    public ReviewResponseDto(Review entity) {
        this.id = entity.getId();
        this.postId = entity.getTravelPost().getId();
        this.postTitle = entity.getTravelPost().getTitle();
        this.rating = entity.getRating();
        this.comment = entity.getComment();
        this.createdAt = entity.getCreatedAt();
    }
}