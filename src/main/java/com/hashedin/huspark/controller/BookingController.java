package com.hashedin.huspark.controller;

import com.hashedin.huspark.dto.BookingDTOs.BookingRequest;
import com.hashedin.huspark.dto.BookingDTOs.BookingResponse;
import com.hashedin.huspark.service.BookingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/customer/bookings")
@RequiredArgsConstructor
public class BookingController {

    private final BookingService bookingService;
    private final com.hashedin.huspark.service.FeedbackService feedbackService;

    @PostMapping
    public ResponseEntity<BookingResponse> createBooking(
            @AuthenticationPrincipal UserDetails userDetails,
            @Valid @RequestBody BookingRequest request) {
        return ResponseEntity.ok(bookingService.createBooking(userDetails.getUsername(), request));
    }

    @GetMapping
    public ResponseEntity<Page<BookingResponse>> getMyBookings(
            @AuthenticationPrincipal UserDetails userDetails,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        return ResponseEntity.ok(bookingService.getMyBookings(userDetails.getUsername(), pageable));
    }

    @GetMapping("/{bookingId}")
    public ResponseEntity<BookingResponse> getServiceBookingDetails(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable Long bookingId) {
        return ResponseEntity.ok(bookingService.getBookingDetails(userDetails.getUsername(), bookingId));
    }

    @GetMapping("/{bookingId}/receipt")
    public ResponseEntity<com.hashedin.huspark.dto.FeedbackDTOs.ReceiptResponse> getReceipt(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable Long bookingId) {
        return ResponseEntity.ok(feedbackService.getReceipt(userDetails.getUsername(), bookingId));
    }

    @PostMapping("/{bookingId}/rating")
    public ResponseEntity<com.hashedin.huspark.dto.FeedbackDTOs.RatingResponse> submitRating(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable Long bookingId,
            @Valid @RequestBody com.hashedin.huspark.dto.FeedbackDTOs.RatingRequest request) {
        return ResponseEntity.ok(feedbackService.submitRating(userDetails.getUsername(), bookingId, request));
    }
}
