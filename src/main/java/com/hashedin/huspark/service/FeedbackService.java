package com.hashedin.huspark.service;

import com.hashedin.huspark.dto.FeedbackDTOs.*;

public interface FeedbackService {
    RatingResponse submitRating(String fullName, Long bookingId, RatingRequest request);

    TicketResponse createTicket(String fullName, TicketRequest request);

    ReceiptResponse getReceipt(String fullName, Long bookingId);
}
