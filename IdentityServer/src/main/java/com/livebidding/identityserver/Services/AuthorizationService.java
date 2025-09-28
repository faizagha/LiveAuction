package com.livebidding.identityserver.Services;

import com.livebidding.shared.DTOs.AuthorizationDtos.AuthorizationResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AuthorizationService {

    public AuthorizationResponse checkPermission(UUID userId, UUID resourceId, String permission) {
        // TODO: Implement Tier 3 check logic here.
        // 1. Find ResourceUserRelation by userId and resourceId.
        // 2. Check if the role associated with that relation contains the required 'permission'.
        // 3. Return true or false.
        return null;
    }
}