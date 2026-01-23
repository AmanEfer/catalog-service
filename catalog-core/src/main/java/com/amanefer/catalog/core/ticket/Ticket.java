package com.amanefer.catalog.core.ticket;

import com.amanefer.catalog.core.event.model.Event;
import com.amanefer.catalog.core.seat.model.Seat;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@NoArgsConstructor
@Entity
@Table(
        name = "tickets",
        uniqueConstraints = @UniqueConstraint(columnNames = {"event_id", "seat_id"})
)
public class Ticket {

    @Id
    @GeneratedValue
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "event_id",  nullable = false)
    private Event event;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "seat_id",  nullable = false)
    private Seat seat;

    private LocalDateTime soldAt;
    private UUID orderId;

    public Ticket(Event event, Seat seat, UUID orderId) {
        this.event = event;
        this.seat = seat;
        this.orderId = orderId;
        this.soldAt = LocalDateTime.now();
    }
}