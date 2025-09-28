package com.livebidding.auctionserver.Controllers;

import com.livebidding.auctionserver.Services.AuctionService;
import com.livebidding.shared.DTOs.AuctionDtos.*;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/auctions")
@RequiredArgsConstructor
public class AuctionController {

    private final AuctionService auctionService;

    @PostMapping
    public ResponseEntity<AuctionView> createAuction(@Valid @RequestBody CreateAuctionRequest request, Authentication authentication) {
        AuctionView newAuction = auctionService.createAuction(request, authentication);
        return new ResponseEntity<>(newAuction, HttpStatus.CREATED);
    }
    
    @GetMapping
    public ResponseEntity<List<AuctionView>> searchAuctions() {
        // TODO: Add @RequestParam for filtering (e.g., ?status=ACTIVE)
        List<AuctionView> auctions = auctionService.searchAuctions();
        return ResponseEntity.ok(auctions);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AuctionView> getAuctionById(@PathVariable UUID id) {
        AuctionView auction = auctionService.getAuctionById(id);
        return ResponseEntity.ok(auction);
    }
    
    // --- Lifecycle Endpoints ---
    @PostMapping("/{id}/start")
    public ResponseEntity<Void> startAuction(@PathVariable UUID id, Authentication authentication) {
        auctionService.startAuction(id, authentication);
        return ResponseEntity.ok().build();
    }
    
    @PostMapping("/{id}/cancel")
    public ResponseEntity<Void> cancelAuction(@PathVariable UUID id, Authentication authentication) {
        auctionService.cancelAuction(id, authentication);
        return ResponseEntity.ok().build();
    }
    
    // --- Information Endpoints ---
    @GetMapping("/{id}/bids")
    public ResponseEntity<Object> getBidsForAuction(@PathVariable UUID id) {
        // This would likely return a List<BidDto>
        Object bids = auctionService.getBidsForAuction(id);
        return ResponseEntity.ok(bids);
    }
    
    @GetMapping("/{id}/winner")
    public ResponseEntity<Object> getAuctionWinner(@PathVariable UUID id) {
        // This would likely return a WinnerDto
        Object winner = auctionService.getAuctionWinner(id);
        return ResponseEntity.ok(winner);
    }
    
    @GetMapping("/my-auctions")
    public ResponseEntity<List<AuctionView>> getMyAuctions(Authentication authentication) {
        List<AuctionView> auctions = auctionService.getMyAuctions(authentication);
        return ResponseEntity.ok(auctions);
    }
}