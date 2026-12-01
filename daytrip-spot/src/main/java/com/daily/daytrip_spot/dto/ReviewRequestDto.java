package com.daily.daytrip_spot.dto;

import com.daily.daytrip_spot.domain.Review;
import com.daily.daytrip_spot.domain.TravelPost;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class ReviewRequestDto {
    private Integer rating;
    private String comment;

    public Review toEntity(TravelPost travelPost) {
        return Review.builder()
                .rating(rating)
                .comment(comment)
                .travelPost(travelPost)
                .build();
    }
}