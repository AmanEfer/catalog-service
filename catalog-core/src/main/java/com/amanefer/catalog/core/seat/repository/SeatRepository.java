package com.amanefer.catalog.core.seat.repository;

import com.amanefer.catalog.core.seat.model.Seat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.UUID;

public interface SeatRepository extends JpaRepository<Seat, Long> {

    @Query("""
              select s from Seat s
              join fetch s.venue v where v.id =
                          (select e.venue.id from Event e where e.id = :eventId)
            """)
    List<Seat> findAllByEventId(@Param("eventId") UUID eventId);
}
