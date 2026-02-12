package com.hashedin.huspark.controller;

import com.hashedin.huspark.dto.FeedbackDTOs.TicketRequest;
import com.hashedin.huspark.dto.FeedbackDTOs.TicketResponse;
import com.hashedin.huspark.service.FeedbackService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/customer/tickets")
@RequiredArgsConstructor
public class SupportController {

    private final FeedbackService feedbackService;

    @PostMapping
    public ResponseEntity<TicketResponse> createTicket(
            @AuthenticationPrincipal UserDetails userDetails,
            @Valid @RequestBody TicketRequest request) {
        return ResponseEntity.ok(feedbackService.createTicket(userDetails.getUsername(), request));
    }
}
