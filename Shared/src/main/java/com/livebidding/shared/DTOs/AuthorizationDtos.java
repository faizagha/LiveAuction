package com.livebidding.shared.DTOs;

import jakarta.validation.constraints.NotBlank;

import java.util.UUID;

public final class AuthorizationDtos {
    private AuthorizationDtos() {}

    public record AuthorizationResponse(boolean granted) {}

    public record RefreshTokenRequest(
            @NotBlank(message = "Refresh token cannot be blank")
            String refreshToken
    ) {}
}