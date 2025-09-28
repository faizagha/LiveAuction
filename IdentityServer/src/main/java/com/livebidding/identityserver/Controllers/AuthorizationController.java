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

@RestController
@RequestMapping("/api/authorization") // New controller for Tier 3 checks
@RequiredArgsConstructor
public class AuthorizationController {

    private final AuthorizationService authorizationService;

    @GetMapping("/check")
    public ResponseEntity<AuthorizationResponse> checkPermission(
            @RequestParam UUID userId,
            @RequestParam UUID resourceId,
            @RequestParam String permission) {
        
        AuthorizationResponse response = authorizationService.checkPermission(userId, resourceId, permission);
        return ResponseEntity.ok(response);
    }
}