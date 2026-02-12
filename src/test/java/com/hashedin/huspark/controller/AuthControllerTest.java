package com.hashedin.huspark.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.hashedin.huspark.constants.Role;
import com.hashedin.huspark.dto.AuthDTOs.*;
import com.hashedin.huspark.service.AuthService;
import com.hashedin.huspark.utils.JwtUtils;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(AuthController.class)
@AutoConfigureMockMvc(addFilters = false) // Disable filters for simpler testing of controller logic
class AuthControllerTest {

        @Autowired
        private MockMvc mockMvc;

        @Autowired
        private ObjectMapper objectMapper;

        @MockitoBean
        private AuthService authService;

        @MockitoBean
        private JwtUtils jwtUtils;

        @Test
        void registerAdmin_ShouldReturnCreated() throws Exception {
                AdminRegisterRequest request = AdminRegisterRequest.builder()
                                .phone("1234567890")
                                .fullName("Admin")
                                .password("password")
                                .build();

                doNothing().when(authService).registerAdmin(any());

                mockMvc.perform(post("/auth/admin/register")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(request)))
                                .andExpect(status().isCreated());
        }

        @Test
        void loginPublic_ShouldReturnOk() throws Exception {
                PublicLoginRequest request = PublicLoginRequest.builder()
                                .fullName("Test User")
                                .password("password")
                                .role(Role.ROLE_CUSTOMER)
                                .build();

                TokenResponse response = TokenResponse.builder().accessToken("token").build();
                when(authService.loginPublic(any())).thenReturn(response);

                mockMvc.perform(post("/auth/login")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(request)))
                                .andExpect(status().isOk());
        }

        @Test
        @WithMockUser
        void logout_ShouldReturnNoContent() throws Exception {
                mockMvc.perform(post("/auth/logout"))
                                .andExpect(status().isNoContent());
        }
}
