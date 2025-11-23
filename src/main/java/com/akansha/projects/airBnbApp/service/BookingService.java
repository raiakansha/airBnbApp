package com.akansha.projects.airBnbApp.service;

import com.akansha.projects.airBnbApp.dto.BookingDto;
import com.akansha.projects.airBnbApp.dto.HotelReportDto;
import com.akansha.projects.airBnbApp.dto.request.BookingRequest;
import com.akansha.projects.airBnbApp.dto.GuestDto;
import com.stripe.exception.StripeException;
import com.stripe.model.Event;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;


public interface BookingService {

    BookingDto initialiseBooking(BookingRequest bookingRequest);

    BookingDto addGuests(Long bookingId, List<GuestDto> guestDtoList);

     String initiatePayments(Long bookingId);

    void capturePayment(Event event);

    void cancelBooking(Long bookingId);

    String getBookingStatus(Long bookingId);

    List<BookingDto> getAllBookingsForHotelId(Long hotelId);

    HotelReportDto getHotelReport(Long hotelId, LocalDate startDate, LocalDate endDate);

    List<BookingDto> getMyBookings();
}
