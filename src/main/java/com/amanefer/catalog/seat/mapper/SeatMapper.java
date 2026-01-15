package com.amanefer.catalog.seat.mapper;

import com.amanefer.catalog.seat.dto.SeatResponse;
import com.amanefer.catalog.seat.model.Seat;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface SeatMapper {

    SeatResponse toSeatResponse(Seat seat);
}