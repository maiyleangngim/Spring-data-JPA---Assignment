package org.example.ecommerce.features.auth;

import org.example.ecommerce.features.auth.dto.RegisterRequest;
import org.example.ecommerce.features.auth.dto.RegisterResponse;

public interface AuthService {
    RegisterResponse register(RegisterRequest registerRequest);
}
