package com.livebidding.identityserver.Controllers;

import com.livebidding.shared.DTOs.UserDtos;
import com.livebidding.identityserver.Services.AuthenticationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/auth")
public class AuthenticationController {
    private final AuthenticationService authenticationService;

    /**
     * Endpoint for new user registration.
     * On successful registration, it immediately logs the user in and returns auth tokens.
     */
    @PostMapping("/register")
    public ResponseEntity<UserDtos.RegistrationResponse> registerUser(@Valid @RequestBody UserDtos.RegisterRequest registerRequest) {
        UserDtos.RegistrationResponse response = authenticationService.register(registerRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /**
     * Endpoint for user login.
     * Authenticates the user and returns a fresh set of access and refresh tokens.
     */
    @PostMapping("/login")
    public ResponseEntity<UserDtos.AuthResponse> loginUser(@Valid @RequestBody UserDtos.LoginRequest loginRequest) {
        UserDtos.AuthResponse response = authenticationService.login(loginRequest);
        return ResponseEntity.ok(response);
    }

    /**
     * Endpoint to get a new access token using a valid refresh token.
     * This is crucial for our short-lived access token strategy.
     */
//    @PostMapping("/refresh")
//    public ResponseEntity<UserDtos.AuthResponse> refreshToken(@Valid @RequestBody RefreshTokenRequest refreshTokenRequest) {
//        UserDtos.AuthResponse response = authenticationService.refreshToken(refreshTokenRequest);
//        return ResponseEntity.ok(response);
//    }

    /**
     * A protected endpoint to get the currently authenticated user's profile information.
     * The frontend will use this to display user details (e.g., "Welcome, John!").
     */
    @GetMapping("/me")
    public ResponseEntity<UserDtos.UserView> getCurrentUser(Authentication authentication) {
        // Spring Security provides the 'Authentication' object for us
        // if the user's JWT is valid.
        UserDtos.UserView userView = authenticationService.getCurrentUser(authentication);
        return ResponseEntity.ok(userView);
    }
}
