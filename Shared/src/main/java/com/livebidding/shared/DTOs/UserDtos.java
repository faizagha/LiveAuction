package com.livebidding.shared.DTOs;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.util.UUID;

public final class UserDtos {
    private UserDtos() {}

    public record RegisterRequest(
            @NotBlank(message = "First name cannot be blank")
            String firstName,

            @NotBlank(message = "Last name cannot be blank")
            String lastName,

            @NotBlank(message = "Email cannot be blank")
            @Email(message = "Please provide a valid email address")
            String email,

            @NotBlank(message = "Password cannot be blank")
            @Size(min = 8, message = "Password must be at least 8 characters long")
            String password
    ) {}

    public record LoginRequest(
            @NotBlank(message = "Email cannot be blank")
            @Email(message = "Invalid email format")
            String email,

            @NotBlank(message = "Password cannot be blank")
            String password
    ) {}

    public record RegistrationResponse(String message, UserView user) {}

    public record AuthResponse(String accessToken, String refreshToken, UserView user) {}

    public record UserView(UUID id, String firstName, String lastName, String email) {}
}