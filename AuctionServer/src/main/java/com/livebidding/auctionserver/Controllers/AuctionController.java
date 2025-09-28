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
    public ResponseEntity<List<AuctionView>> getAllAuctions() {
        List<AuctionView> auctions = auctionService.getAllAuctions();
        return ResponseEntity.ok(auctions);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AuctionView> getAuctionById(@PathVariable UUID id) {
        AuctionView auction = auctionService.getAuctionById(id);
        return ResponseEntity.ok(auction);
    }
    
    @PostMapping("/{id}/cancel")
    public ResponseEntity<Void> cancelAuction(@PathVariable UUID id, Authentication authentication) {
        auctionService.cancelAuction(id, authentication);
        return ResponseEntity.ok().build();
    }
}