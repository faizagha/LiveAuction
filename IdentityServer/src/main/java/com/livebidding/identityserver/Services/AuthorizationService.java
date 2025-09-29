package com.livebidding.identityserver.Services;

import com.livebidding.identityserver.Entities.ResourceUserRelation;
import com.livebidding.identityserver.Entities.Role;
import com.livebidding.identityserver.Exceptions.ResourceNotFoundException;
import com.livebidding.identityserver.Repositories.ResourceUserRelationRepository;
import com.livebidding.identityserver.Repositories.RoleRepository;
import com.livebidding.shared.Constants.RoleConstants;
import com.livebidding.shared.DTOs.AuthorizationDtos.AuthorizationResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthorizationService {
    private final ResourceUserRelationRepository resourceUserRelationRepository;
    private final RoleRepository roleRepository;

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

    public void createOwnerRelationship(UUID itemId, UUID ownerId) {
        log.info("Creating owner relationship for item {} and user {}", itemId, ownerId);
        Role ownerRole = roleRepository.findByName(RoleConstants.ROLE_ITEM_OWNER)
                .orElseThrow(() -> new ResourceNotFoundException("ROLE_ITEM_OWNER not found in database."));

        ResourceUserRelation newRelation = ResourceUserRelation.builder()
                .resourceId(itemId)
                .userId(ownerId)
                .role(ownerRole)
                .build();

        resourceUserRelationRepository.save(newRelation);
        log.info("Successfully created owner relationship.");
    }

    public void createAuctioneerRelationship(UUID auctionId, UUID auctioneerId) {
        log.info("Creating auctioneer relationship for auction {} and user {}", auctionId, auctioneerId);
        Role auctioneerRole = roleRepository.findByName(RoleConstants.ROLE_AUCTIONEER)
                .orElseThrow(() -> new ResourceNotFoundException("ROLE_AUCTIONEER not found in database."));

        ResourceUserRelation newRelation = ResourceUserRelation.builder()
                .resourceId(auctionId)
                .userId(auctioneerId)
                .role(auctioneerRole)
                .build();

        resourceUserRelationRepository.save(newRelation);
        log.info("Successfully created auctioneer relationship.");
    }
}