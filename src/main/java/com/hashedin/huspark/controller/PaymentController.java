package com.hashedin.huspark.controller;

import com.hashedin.huspark.dto.PaymentDTOs.PaymentRequest;
import com.hashedin.huspark.dto.PaymentDTOs.PaymentConfirmRequest;
import com.hashedin.huspark.dto.PaymentDTOs.PaymentResponse;
import com.hashedin.huspark.service.PaymentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/customer/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping
    public ResponseEntity<PaymentResponse> initiatePayment(
            @AuthenticationPrincipal UserDetails userDetails,
            @Valid @RequestBody PaymentRequest request) {
        return ResponseEntity.ok(paymentService.initiatePayment(userDetails.getUsername(), request));
    }

    @GetMapping("/{paymentId}")
    public ResponseEntity<PaymentResponse> getPaymentDetails(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable Long paymentId) {
        return ResponseEntity.ok(paymentService.getPaymentDetails(userDetails.getUsername(), paymentId));
    }

    @PostMapping("/{paymentId}/confirm")
    public ResponseEntity<PaymentResponse> confirmPayment(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable Long paymentId,
            @Valid @RequestBody PaymentConfirmRequest request) {
        return ResponseEntity.ok(paymentService.confirmPayment(userDetails.getUsername(), paymentId, request));
    }
}
