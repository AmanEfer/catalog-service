package com.amanefer.catalog.core.event.repository;

import com.amanefer.catalog.core.event.model.Event;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface EventRepository extends JpaRepository<Event, UUID> {
}
