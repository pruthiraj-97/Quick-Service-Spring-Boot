package com.hashedin.huspark.service;

import com.hashedin.huspark.dto.PricingDTOs.QuoteRequest;
import com.hashedin.huspark.dto.PricingDTOs.QuoteResponse;

public interface PricingService {
    QuoteResponse calculateQuote(QuoteRequest request);
}
