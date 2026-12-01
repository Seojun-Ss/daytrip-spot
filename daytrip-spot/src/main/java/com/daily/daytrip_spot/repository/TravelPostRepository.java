package com.daily.daytrip_spot.repository;

import com.daily.daytrip_spot.domain.TransportType;
import com.daily.daytrip_spot.domain.TravelPost;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TravelPostRepository extends JpaRepository<TravelPost, Long> {
    List<TravelPost> findByTransportType(TransportType transportType);
}