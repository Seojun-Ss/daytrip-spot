package com.daily.daytrip_spot.dto;

import com.daily.daytrip_spot.domain.TransportType;
import com.daily.daytrip_spot.domain.TravelPost;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class TravelPostRequestDto {
    private String title;
    private String region;
    private TransportType transportType;
    private String content;

    public TravelPost toEntity() {
        return TravelPost.builder()
                .title(title)
                .region(region)
                .transportType(transportType)
                .content(content)
                .build();
    }
}