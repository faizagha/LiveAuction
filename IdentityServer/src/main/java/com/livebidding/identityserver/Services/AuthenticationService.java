package com.livebidding.identityserver.Services;

import com.livebidding.identityserver.Exceptions.ResourceNotFoundException;
import com.livebidding.shared.DTOs.UserDtos;
import com.livebidding.identityserver.Entities.RefreshToken;
import com.livebidding.identityserver.Entities.Role;
import com.livebidding.identityserver.Entities.User;
import com.livebidding.identityserver.Exceptions.UserAlreadyExistsException;
import com.livebidding.identityserver.Repositories.RefreshTokenRepository;
import com.livebidding.identityserver.Repositories.RoleRepository;
import com.livebidding.identityserver.Repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.Set;
import java.util.UUID;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthenticationService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final RefreshTokenRepository refreshTokenRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    @Transactional
    public UserDtos.RegistrationResponse register(UserDtos.RegisterRequest registerRequest) {
        log.info("Attempting to register new user with email: {}", registerRequest.email());

        userRepository.findByEmail(registerRequest.email()).ifPresent(user -> {
            log.warn("Registration failed: email {} already exists.", registerRequest.email());
            throw new UserAlreadyExistsException("User with email " + user.getEmail() + " already exists.");
        });

        Role userRole = roleRepository.findByName("ROLE_USER")
                .orElseThrow(() -> {
                    log.error("CRITICAL: Role 'ROLE_USER' not found. Data seeder must be run.");
                    return new ResourceNotFoundException("Role 'ROLE_USER' not found. Please ensure the data seeder has run.");
                });

        User newUser = User.builder()
                .email(registerRequest.email())
                .password(passwordEncoder.encode(registerRequest.password()))
                .firstName(registerRequest.firstName())
                .lastName(registerRequest.lastName())
                .roles(Set.of(userRole))
                .build();
        userRepository.save(newUser);
        log.info("Successfully registered user with ID: {} and email: {}", newUser.getId(), newUser.getEmail());

        UserDtos.UserView userView = new UserDtos.UserView(
                newUser.getId(),
                newUser.getFirstName(),
                newUser.getLastName(),
                newUser.getEmail()
        );

        return new UserDtos.RegistrationResponse("User registered successfully. Please check your email for verification.", userView);
    }

    @Transactional
    public UserDtos.AuthResponse login(UserDtos.LoginRequest loginRequest) {
        log.info("Attempting login for user: {}", loginRequest.email());

        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequest.email(), loginRequest.password())
        );

        User user = (User) authentication.getPrincipal();
        String accessToken = jwtService.generateAccessToken(user);
        RefreshToken refreshToken = createAndSaveRefreshToken(user);

        log.info("User {} logged in successfully.", user.getEmail());

        return new UserDtos.AuthResponse(
                accessToken,
                refreshToken.getToken(),
                new UserDtos.UserView(user.getId(), user.getFirstName(), user.getLastName(), user.getEmail())
        );
    }


    public UserDtos.UserView getCurrentUser(Authentication authentication) {
        User user = (User) authentication.getPrincipal();
        log.info("Fetching current user profile for: {}", user.getEmail());
        return new UserDtos.UserView(user.getId(), user.getFirstName(), user.getLastName(), user.getEmail());
    }

    private RefreshToken createAndSaveRefreshToken(User user) {
        RefreshToken refreshToken = RefreshToken.builder()
                .user(user)
                .token(UUID.randomUUID().toString())
                .expiryDate(Instant.now().plusMillis(604800000)) // 7 days
                .build();
        refreshTokenRepository.save(refreshToken);
        log.debug("Created and saved new refresh token {} for user {}", refreshToken.getId(), user.getEmail());
        return refreshToken;
    }
}

