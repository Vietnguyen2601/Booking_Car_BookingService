package com.example.booking.mappers;

import com.example.booking.dtos.requests.BookingRequest;
import com.example.booking.dtos.response.BookingResponse;
import com.example.booking.entities.Booking;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface BookingMapper {

    BookingResponse mapToBookingResponse(Booking booking);

    @Mapping(target = "id", ignore = true)
    Booking map(BookingRequest bookingRequest);

}
