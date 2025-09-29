package com.livebidding.identityserver.Services;

import com.livebidding.identityserver.Entities.ResourceUserRelation;
import com.livebidding.identityserver.Entities.Role;
import com.livebidding.identityserver.Exceptions.ResourceNotFoundException;
import com.livebidding.identityserver.Repositories.ResourceUserRelationRepository;
import com.livebidding.shared.DTOs.AuthorizationDtos.AuthorizationResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AuthorizationService {
    private final ResourceUserRelationRepository resourceUserRelationRepository;

    public AuthorizationResponse checkPermission(UUID userId, UUID resourceId, String requestedPermission) {
        ResourceUserRelation relation = resourceUserRelationRepository.findByUserIdAndResourceId(userId, resourceId)
                .orElseThrow(() -> new ResourceNotFoundException("No relation found for user and resource"));
        boolean isPermitted = relation.getRole()
                .getPermissions()
                .stream()
                .anyMatch(permission -> permission.getName().equalsIgnoreCase(requestedPermission));
        return new AuthorizationResponse(
            isPermitted
        );
    }
}