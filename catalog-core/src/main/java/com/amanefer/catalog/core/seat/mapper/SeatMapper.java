package com.amanefer.catalog.core.seat.mapper;

import com.amanefer.catalog.api.seat.dto.SeatResponse;
import com.amanefer.catalog.core.seat.model.Seat;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface SeatMapper {

    SeatResponse toSeatResponse(Seat seat);
}