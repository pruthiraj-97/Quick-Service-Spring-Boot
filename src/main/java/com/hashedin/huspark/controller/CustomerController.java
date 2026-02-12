package com.hashedin.huspark.controller;

import com.hashedin.huspark.dto.AddressDTOs.AddressRequest;
import com.hashedin.huspark.dto.AddressDTOs.AddressResponse;
import com.hashedin.huspark.dto.CustomerProfileDTOs.ProfileResponse;
import com.hashedin.huspark.dto.CustomerProfileDTOs.ProfileUpdateRequest;
import com.hashedin.huspark.service.CustomerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customer")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService customerService;

    @GetMapping("/profile")
    public ResponseEntity<ProfileResponse> getProfile(@AuthenticationPrincipal UserDetails userDetails) {
        return ResponseEntity.ok(customerService.getProfile(userDetails.getUsername()));
    }

    @PatchMapping("/profile")
    public ResponseEntity<ProfileResponse> updateProfile(
            @AuthenticationPrincipal UserDetails userDetails,
            @Valid @RequestBody ProfileUpdateRequest request) {
        return ResponseEntity.ok(customerService.updateProfile(userDetails.getUsername(), request));
    }

    @GetMapping("/addresses")
    public ResponseEntity<List<AddressResponse>> getAddresses(@AuthenticationPrincipal UserDetails userDetails) {
        return ResponseEntity.ok(customerService.getAddresses(userDetails.getUsername()));
    }

    @PostMapping("/addresses")
    public ResponseEntity<AddressResponse> addAddress(
            @AuthenticationPrincipal UserDetails userDetails,
            @Valid @RequestBody AddressRequest request) {
        return ResponseEntity.ok(customerService.addAddress(userDetails.getUsername(), request));
    }
}
