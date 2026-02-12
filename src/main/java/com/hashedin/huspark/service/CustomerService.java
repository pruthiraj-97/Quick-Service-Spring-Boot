package com.hashedin.huspark.service;

import com.hashedin.huspark.dto.AddressDTOs.AddressRequest;
import com.hashedin.huspark.dto.AddressDTOs.AddressResponse;
import com.hashedin.huspark.dto.CustomerProfileDTOs.ProfileResponse;
import com.hashedin.huspark.dto.CustomerProfileDTOs.ProfileUpdateRequest;

import java.util.List;

public interface CustomerService {
    ProfileResponse getProfile(String fullName);

    ProfileResponse updateProfile(String fullName, ProfileUpdateRequest request);

    List<AddressResponse> getAddresses(String fullName);

    AddressResponse addAddress(String fullName, AddressRequest request);
}
