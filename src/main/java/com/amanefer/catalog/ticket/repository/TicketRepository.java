package com.amanefer.catalog.ticket.repository;

import com.amanefer.catalog.ticket.model.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface TicketRepository extends JpaRepository<Ticket, UUID> {

    boolean existsByOrderId(UUID orderId);

    boolean existsByEventIdAndSeatId(UUID eventId, Long seatId);
}
