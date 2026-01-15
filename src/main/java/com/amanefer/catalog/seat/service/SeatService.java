package com.amanefer.catalog.seat.service;

import com.amanefer.catalog.seat.mapper.SeatMapper;
import com.amanefer.catalog.seat.repository.SeatRepository;
import com.amanefer.catalog.seat.dto.SeatResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class SeatService {

    private final SeatRepository seatRepository;
    private final SeatMapper seatMapper;

    @Transactional(readOnly = true)
    public List<SeatResponse> getSeatsByEventId(UUID eventId) {
        return seatRepository.findAllByEventId(eventId).stream()
                .map(seatMapper::toSeatResponse)
                .toList();
    }
}
