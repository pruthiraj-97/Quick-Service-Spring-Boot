package com.hashedin.huspark.service.serviceimpl;

import com.hashedin.huspark.dto.PricingDTOs.QuoteRequest;
import com.hashedin.huspark.dto.PricingDTOs.QuoteResponse;
import com.hashedin.huspark.model.Service;
import com.hashedin.huspark.repository.ServiceRepository;
import com.hashedin.huspark.service.PricingService;
import lombok.RequiredArgsConstructor;

@org.springframework.stereotype.Service
@RequiredArgsConstructor
public class PricingServiceImpl implements PricingService {

    private final ServiceRepository serviceRepository;

    @Override
    public QuoteResponse calculateQuote(QuoteRequest request) {
        Service service = serviceRepository.findById(request.getServiceId())
                .orElseThrow(() -> new RuntimeException("Service not found with id: " + request.getServiceId()));

        double basePrice = service.getBasePrice();
        double additionalCharges = 0.0;
        int duration = request.getDurationMinutes();

        // Simple duration scaling: after 60 minutes, 90 rupees per hour
        if (duration > 60) {
            int extraMinutes = duration - 60;
            int extraHours = (int) Math.ceil(extraMinutes / 60.0);
            additionalCharges = extraHours * 90.0;
        }

        double subTotal = basePrice + additionalCharges;
        double discount = 0.0;

        if ("NEW50".equalsIgnoreCase(request.getCouponCode())) {
            discount = 50.0;
        }

        double totalAmount = Math.max(0.0, subTotal - discount);

        return QuoteResponse.builder()
                .serviceId(service.getId())
                .serviceName(service.getName())
                .basePrice(basePrice)
                .additionalCharges(additionalCharges)
                .discount(discount)
                .totalAmount(totalAmount)
                .durationMinutes(duration)
                .build();
    }
}
