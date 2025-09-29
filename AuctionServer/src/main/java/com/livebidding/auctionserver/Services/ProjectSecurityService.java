package com.livebidding.auctionserver.Services;

import com.livebidding.auctionserver.Entities.Auction;
import com.livebidding.auctionserver.Repositories.AuctionRepository;
import com.livebidding.serviceclients.Clients.IdentityServerClient;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.util.UUID;

@Component("projectSecurity")
@RequiredArgsConstructor
public class ProjectSecurityService {

    private final AuctionRepository auctionRepository;
    private final IdentityServerClient identityServerClient;

    /**
     * Tier 1 Check: Verifies if the authenticated user is the auctioneer for a specific auction.
     * This check is fast as it only uses the local AuctionServer database.
     */
    public boolean isAuctionOwner(Authentication authentication, UUID auctionId) {
        if (authentication == null) {
            return false;
        }

        Auction auction = auctionRepository.findById(auctionId).orElse(null);
        if (auction == null) {
            return false;
        }

        UUID principalId = UUID.fromString(authentication.getName());
        return auction.getAuctioneerId().equals(principalId);
    }

    /**
     * Tier 3 (Hybrid) Check: Verifies if the authenticated user is the owner of the ITEM
     * associated with a specific auction.
     * This requires a call to the IdentityServer.
     */
    public boolean isItemOwnerOfAuction(Authentication authentication, UUID auctionId) {
        if (authentication == null) {
            return false;
        }

        // Step 1: Local lookup to get the itemId from the auction
        Auction auction = auctionRepository.findById(auctionId).orElse(null);
        if (auction == null) {
            return false;
        }
        UUID itemId = auction.getItemId();

        // Step 2: Make the remote call to the IdentityServer
        String jwtToken = getCurrentJwt();

        // We are checking if the user has a relationship with the ITEM, not the auction.
        // We'll need a specific permission for this, e.g., "ITEM_MANAGE_AUCTION".
        return identityServerClient.checkPermission(
                jwtToken,
                itemId,
                "ITEM_MANAGE_AUCTION"
        );
    }

    /**
     * Helper method to extract the raw JWT from the current HTTP request context.
     */
    private String getCurrentJwt() {
        var requestAttributes = RequestContextHolder.getRequestAttributes();
        if (requestAttributes instanceof ServletRequestAttributes) {
            HttpServletRequest request = ((ServletRequestAttributes) requestAttributes).getRequest();
            final String authHeader = request.getHeader(HttpHeaders.AUTHORIZATION);
            if (authHeader != null && authHeader.startsWith("Bearer ")) {
                return authHeader.substring(7);
            }
        }
        return null;
    }
}