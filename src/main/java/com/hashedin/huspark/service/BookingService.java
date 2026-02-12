package com.hashedin.huspark.service;

import com.hashedin.huspark.dto.BookingDTOs.BookingRequest;
import com.hashedin.huspark.dto.BookingDTOs.BookingResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface BookingService {
    BookingResponse createBooking(String fullName, BookingRequest request);

    Page<BookingResponse> getMyBookings(String fullName, Pageable pageable);

    BookingResponse getBookingDetails(String fullName, Long bookingId);
}
