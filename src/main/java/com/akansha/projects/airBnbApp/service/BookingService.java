package com.akansha.projects.airBnbApp.service;

import com.akansha.projects.airBnbApp.dto.BookingDto;
import com.akansha.projects.airBnbApp.dto.request.BookingRequest;
import com.akansha.projects.airBnbApp.dto.GuestDto;

import java.util.List;


public interface BookingService {

    BookingDto initialiseBooking(BookingRequest bookingRequest);

    BookingDto addGuests(Long bookingId, List<GuestDto> guestDtoList);

     String initiatePayments(Long bookingId);
}
