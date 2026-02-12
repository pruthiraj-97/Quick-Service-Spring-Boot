package com.hashedin.huspark.service;

import com.hashedin.huspark.dto.AuthDTOs.*;

public interface AuthService {
    void registerAdmin(AdminRegisterRequest request);

    void registerPublic(PublicRegisterRequest request);

    TokenResponse loginAdmin(AdminLoginRequest request);

    TokenResponse loginPublic(PublicLoginRequest request);
}
