package com.amanefer.catalog.core.event.mapper;

import com.amanefer.catalog.api.event.dto.EventResponse;
import com.amanefer.catalog.core.event.model.Event;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface EventMapper {

    @Mapping(source = "venue.name", target = "venueName")
    EventResponse toResponse(Event event);
}