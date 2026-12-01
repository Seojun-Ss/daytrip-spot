package com.daily.daytrip_spot.controller;

import com.daily.daytrip_spot.domain.TransportType;
import com.daily.daytrip_spot.dto.TravelPostRequestDto;
import com.daily.daytrip_spot.dto.TravelPostResponseDto;
import com.daily.daytrip_spot.service.TravelPostService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/posts")
public class TravelPostApiController {

    private final TravelPostService travelPostService;

    @PostMapping
    public ResponseEntity<Long> create(@RequestBody TravelPostRequestDto requestDto) {
        return ResponseEntity.ok(travelPostService.create(requestDto));
    }

    @GetMapping
    public ResponseEntity<List<TravelPostResponseDto>> findAll(
            @RequestParam(name = "type", required = false) TransportType type) {
        return ResponseEntity.ok(travelPostService.findAll(type));
    }

    @GetMapping("/{id}")
    public ResponseEntity<TravelPostResponseDto> findById(@PathVariable("id") Long id) {
        return ResponseEntity.ok(travelPostService.findById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Long> update(@PathVariable("id") Long id, @RequestBody TravelPostRequestDto requestDto) {
        return ResponseEntity.ok(travelPostService.update(id, requestDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Long id) {
        travelPostService.delete(id);
        return ResponseEntity.noContent().build();
    }
}