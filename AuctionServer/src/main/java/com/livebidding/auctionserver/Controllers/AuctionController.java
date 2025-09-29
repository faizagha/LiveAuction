package com.livebidding.auctionserver.Controllers;

import com.livebidding.auctionserver.Services.AuctionService;
import com.livebidding.shared.DTOs.AuctionDtos.*;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/auctions")
@RequiredArgsConstructor
@EnableMethodSecurity // IMPORTANT: This annotation activates @PreAuthorize
public class AuctionController {

    private final AuctionService auctionService;

    /**
     * Creates a new auction from a claimed item.
     * Auth: Only users with ROLE_AUCTIONEER can create auctions.
     */
    @PostMapping
    @PreAuthorize("hasAuthority('ROLE_AUCTIONEER')")
    public ResponseEntity<AuctionView> createAuction(@Valid @RequestBody CreateAuctionRequest request, Authentication authentication) {
        AuctionView newAuction = auctionService.createAuction(request, authentication);
        return new ResponseEntity<>(newAuction, HttpStatus.CREATED);
    }

    /**
     * Public endpoint to search for and list auctions.
     * Auth: Public.
     */
    @GetMapping
    public ResponseEntity<List<AuctionView>> searchAuctions() {
        // TODO: Add @RequestParam for filtering (e.g., ?status=ACTIVE)
        List<AuctionView> auctions = auctionService.searchAuctions();
        return ResponseEntity.ok(auctions);
    }

    /**
     * Public endpoint to get details of a single auction.
     * Auth: Public.
     */
    @GetMapping("/{id}")
    public ResponseEntity<AuctionView> getAuctionById(@PathVariable UUID id) {
        AuctionView auction = auctionService.getAuctionById(id);
        return ResponseEntity.ok(auction);
    }

    /**
     * Starts a scheduled auction.
     * Auth: Only the auctioneer who created the auction can start it (Tier 1 Check).
     */
    @PostMapping("/{id}/start")
    @PreAuthorize("@projectSecurity.isAuctionOwner(authentication, #id)")
    public ResponseEntity<Void> startAuction(@PathVariable UUID id, Authentication authentication) {
        auctionService.startAuction(id, authentication);
        return ResponseEntity.ok().build();
    }

    /**
     * Cancels a scheduled auction.
     * Auth: Can be cancelled by the auctioneer (Tier 1) OR the owner of the item (Tier 3).
     */
    @PostMapping("/{id}/cancel")
    @PreAuthorize("@projectSecurity.isAuctionOwner(authentication, #id) or @projectSecurity.isItemOwnerOfAuction(authentication, #id)")
    public ResponseEntity<Void> cancelAuction(@PathVariable UUID id, Authentication authentication) {
        auctionService.cancelAuction(id, authentication);
        return ResponseEntity.ok().build();
    }

    /**
     * Retrieves the bid history for an auction.
     * Auth: Public for transparency.
     */
    @GetMapping("/{id}/bids")
    public ResponseEntity<List<BidView>> getBidsForAuction(@PathVariable UUID id) {
        List<BidView> bids = auctionService.getBidsForAuction(id);
        return ResponseEntity.ok(bids);
    }

    /**
     * Retrieves the winner of a finished auction.
     * Auth: Public.
     */
    @GetMapping("/{id}/winner")
    public ResponseEntity<AuctionWinnerView> getAuctionWinner(@PathVariable UUID id) {
        AuctionWinnerView winner = auctionService.getAuctionWinner(id);
        return ResponseEntity.ok(winner);
    }

    /**
     * Retrieves all auctions managed by the currently logged-in auctioneer.
     * Auth: Only users with ROLE_AUCTIONEER.
     */
    @GetMapping("/my-auctions")
    @PreAuthorize("hasAuthority('ROLE_AUCTIONEER')")
    public ResponseEntity<List<AuctionView>> getMyAuctions(Authentication authentication) {
        List<AuctionView> auctions = auctionService.getMyAuctions(authentication);
        return ResponseEntity.ok(auctions);
    }
}