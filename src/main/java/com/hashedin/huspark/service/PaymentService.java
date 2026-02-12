package com.hashedin.huspark.service;

import com.hashedin.huspark.dto.PaymentDTOs.*;

public interface PaymentService {
    PaymentResponse initiatePayment(String fullName, PaymentRequest request);

    PaymentResponse getPaymentDetails(String fullName, Long paymentId);

    PaymentResponse confirmPayment(String fullName, Long paymentId, PaymentConfirmRequest request);
}
