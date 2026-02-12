package com.hashedin.huspark.controller;

import com.hashedin.huspark.dto.PricingDTOs.QuoteRequest;
import com.hashedin.huspark.dto.PricingDTOs.QuoteResponse;
import com.hashedin.huspark.service.PricingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/pricing")
@RequiredArgsConstructor
public class PricingController {

    private final PricingService pricingService;

    @GetMapping("/quote")
    public ResponseEntity<QuoteResponse> getQuote(@Valid @ModelAttribute QuoteRequest request) {
        return ResponseEntity.ok(pricingService.calculateQuote(request));
    }
}
