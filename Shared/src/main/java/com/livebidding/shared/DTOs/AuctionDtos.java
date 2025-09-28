package com.livebidding.shared.DTOs;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import java.time.Instant;
import java.util.UUID;

public final class AuctionDtos {
    private AuctionDtos() {}
    
    public record CreateAuctionRequest(
        @NotNull(message = "Item ID cannot be null")
        UUID itemId,
        
        @NotNull(message = "Start time cannot be null")
        @Future(message = "Auction start time must be in the future")
        Instant startTime,
        
        @Future(message = "Auction end time must be in the future")
        Instant endTime
    ) {}
    
    public record AuctionView(UUID id, UUID itemId, UUID auctioneerId, Instant startTime, Instant endTime, String status) {}
}