package com.livebidding.identityserver.Controllers;

import com.livebidding.identityserver.Services.AuthorizationService;
import com.livebidding.shared.DTOs.AuthorizationDtos.AuthorizationResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

import org.springframework.security.core.Authentication;

@RestController
@RequestMapping("/api/authorization")
@RequiredArgsConstructor
public class AuthorizationController {

    private final AuthorizationService authorizationService;

    @GetMapping("/check-permission")
    public ResponseEntity<AuthorizationResponse> checkPermission(
            Authentication authentication,
            @RequestParam UUID resourceId,
            @RequestParam String permission) {

        UUID userId = UUID.fromString(authentication.getName());

        AuthorizationResponse response = authorizationService.checkPermission(userId, resourceId, permission);
        return ResponseEntity.ok(response);
    }
}