package com.hashedin.huspark.service.serviceimpl;

import com.hashedin.huspark.constants.BookingStatus;
import com.hashedin.huspark.constants.PaymentStatus;
import com.hashedin.huspark.dto.PaymentDTOs.PaymentRequest;
import com.hashedin.huspark.dto.PaymentDTOs.PaymentConfirmRequest;
import com.hashedin.huspark.dto.PaymentDTOs.PaymentResponse;
import com.hashedin.huspark.exceptions.ResourceNotFoundException;
import com.hashedin.huspark.model.Booking;
import com.hashedin.huspark.model.Payment;
import com.hashedin.huspark.model.User;
import com.hashedin.huspark.repository.BookingRepository;
import com.hashedin.huspark.repository.PaymentRepository;
import com.hashedin.huspark.repository.UserRepository;
import com.hashedin.huspark.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@org.springframework.stereotype.Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentRepository;
    private final BookingRepository bookingRepository;
    private final UserRepository userRepository;

    @Override
    @Transactional
    public PaymentResponse initiatePayment(String fullName, PaymentRequest request) {
        User user = userRepository.findByFullName(fullName)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Booking booking = bookingRepository.findById(request.getBookingId())
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found"));

        if (!booking.getCustomer().getId().equals(user.getId())) {
            throw new RuntimeException("Booking does not belong to the user");
        }

        if (booking.getStatus() != BookingStatus.PENDING_PAYMENT) {
            throw new RuntimeException("Booking is not in PENDING_PAYMENT state");
        }

        // Check if payment already exists for this booking
        Payment payment = paymentRepository.findByBookingId(booking.getId())
                .orElseGet(() -> Payment.builder()
                        .booking(booking)
                        .amount(booking.getTotalAmount())
                        .status(PaymentStatus.PENDING)
                        .transactionId(UUID.randomUUID().toString())
                        .build());

        // If it was already SUCCESS, don't allow re-initiation
        if (payment.getStatus() == PaymentStatus.SUCCEEDED) {
            throw new RuntimeException("Payment already succeeded for this booking");
        }

        // Update to pending if it was failed before
        payment.setStatus(PaymentStatus.PENDING);
        payment.setTransactionId(UUID.randomUUID().toString());

        Payment saved = paymentRepository.save(payment);
        return mapToResponse(saved);
    }

    @Override
    public PaymentResponse getPaymentDetails(String fullName, Long paymentId) {
        User user = userRepository.findByFullName(fullName)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Payment payment = paymentRepository.findById(paymentId)
                .orElseThrow(() -> new ResourceNotFoundException("Payment not found"));

        if (!payment.getBooking().getCustomer().getId().equals(user.getId())) {
            throw new ResourceNotFoundException("Payment not found for this user");
        }

        return mapToResponse(payment);
    }

    @Override
    @Transactional
    public PaymentResponse confirmPayment(String fullName, Long paymentId, PaymentConfirmRequest request) {
        User user = userRepository.findByFullName(fullName)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Payment payment = paymentRepository.findById(paymentId)
                .orElseThrow(() -> new ResourceNotFoundException("Payment not found"));

        if (!payment.getBooking().getCustomer().getId().equals(user.getId())) {
            throw new RuntimeException("Unauthorized to confirm this payment");
        }

        if (payment.getStatus() != PaymentStatus.PENDING) {
            throw new RuntimeException("Payment is not in PENDING state");
        }

        payment.setStatus(request.getStatus());

        if (request.getStatus() == PaymentStatus.SUCCEEDED) {
            Booking booking = payment.getBooking();
            booking.setStatus(BookingStatus.CONFIRMED);
            bookingRepository.save(booking);
        }

        Payment saved = paymentRepository.save(payment);
        return mapToResponse(saved);
    }

    private PaymentResponse mapToResponse(Payment payment) {
        return PaymentResponse.builder()
                .id(payment.getId())
                .bookingId(payment.getBooking().getId())
                .amount(payment.getAmount())
                .status(payment.getStatus().name())
                .transactionId(payment.getTransactionId())
                .createdAt(payment.getCreatedAt())
                .build();
    }
}
