package com.daily.daytrip_spot.service;

import com.daily.daytrip_spot.domain.TransportType;
import com.daily.daytrip_spot.domain.TravelPost;
import com.daily.daytrip_spot.dto.TravelPostRequestDto;
import com.daily.daytrip_spot.dto.TravelPostResponseDto;
import com.daily.daytrip_spot.repository.TravelPostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class TravelPostService {

    private final TravelPostRepository travelPostRepository;

    @Transactional
    public Long create(TravelPostRequestDto requestDto) {
        return travelPostRepository.save(requestDto.toEntity()).getId();
    }

    public List<TravelPostResponseDto> findAll(TransportType transportType) {
        List<TravelPost> posts = (transportType != null)
                ? travelPostRepository.findByTransportType(transportType)
                : travelPostRepository.findAll();

        return posts.stream()
                .map(TravelPostResponseDto::new)
                .toList();
    }

    public TravelPostResponseDto findById(Long id) {
        TravelPost post = travelPostRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("해당 게시글이 존재하지 않습니다. id=" + id));
        return new TravelPostResponseDto(post);
    }

    @Transactional
    public Long update(Long id, TravelPostRequestDto requestDto) {
        TravelPost post = travelPostRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("해당 게시글이 존재하지 않습니다. id=" + id));

        post.update(
                requestDto.getTitle(),
                requestDto.getRegion(),
                requestDto.getTransportType(),
                requestDto.getContent()
        );
        return id;
    }

    @Transactional
    public void delete(Long id) {
        TravelPost post = travelPostRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("해당 게시글이 존재하지 않습니다. id=" + id));
        travelPostRepository.delete(post);
    }
}