package com.livebidding.shared.DTOs;

import com.livebidding.shared.DTOs.UserDtos.UserView;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;

import java.io.Serializable;
import java.time.Instant;
import java.util.UUID;

public final class AuctionDtos {
    private AuctionDtos() {}

    // --- Request DTOs ---
    public record CreateAuctionRequest(
            @NotNull(message = "Item ID cannot be null") UUID itemId,
            @NotNull(message = "Start time cannot be null") @Future Instant startTime,
            @Future Instant endTime
    ) implements Serializable {}

    // --- View DTOs ---
    public record AuctionView(
            UUID id,
            UUID itemId,
            UUID auctioneerId,
            Instant startTime,
            Instant endTime,
            String status
    ) implements Serializable {}

    /**
     * Represents a single bid in an auction's history.
     * We only include basic bidder info to protect privacy.
     */
    public record BidView(
            UUID bidId,
            UUID bidderId,
            String bidderFirstName,
            double amount,
            Instant timestamp
    ) implements Serializable {}

    /**
     * A comprehensive DTO representing the final result of a completed auction.
     */
    public record AuctionWinnerView(
            AuctionView auctionDetails,
            UserView winnerDetails,
            BidView winningBid
    ) implements Serializable {}
}
