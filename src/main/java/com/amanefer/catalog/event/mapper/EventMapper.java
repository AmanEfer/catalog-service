package com.amanefer.catalog.event.mapper;

import com.amanefer.catalog.event.dto.EventResponse;
import com.amanefer.catalog.event.model.Event;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface EventMapper {

    @Mapping(source = "venue.name", target = "venueName")
    EventResponse toResponse(Event event);
}