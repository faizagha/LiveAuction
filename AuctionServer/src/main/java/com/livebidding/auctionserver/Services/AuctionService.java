package com.livebidding.auctionserver.Services;

import com.livebidding.auctionserver.Entities.Auction;
import com.livebidding.auctionserver.Repositories.AuctionRepository;
import com.livebidding.shared.DTOs.AuctionDtos.*;
import com.livebidding.auctionserver.Exceptions.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuctionService {

    private final AuctionRepository auctionRepository;

    @Transactional
    public AuctionView createAuction(CreateAuctionRequest request, Authentication authentication) {
        UUID auctioneerId = UUID.fromString(authentication.getName());
        log.info("Creating auction for item {} by auctioneer {}", request.itemId(), auctioneerId);
        
        // TODO: Add authorization check - only an AUCTIONEER role can create an auction.

        Auction newAuction = Auction.builder()
                .itemId(request.itemId())
                .auctioneerId(auctioneerId)
                .startTime(request.startTime())
                .endTime(request.endTime())
                .status("SCHEDULED")
                .build();
        
        Auction savedAuction = auctionRepository.save(newAuction);
        log.info("Successfully created auction with ID {}", savedAuction.getId());

        // TODO: Implement asynchronous creation of ResourceUserRelation in IdentityServer.
        // 1. Publish an "AUCTION_CREATED" event to RabbitMQ.
        // 2. The event payload should contain: { resourceId: savedAuction.getId(), userId: auctioneerId, role: "ROLE_AUCTIONEER" }
        // 3. The IdentityServer will listen for this event and create the corresponding ResourceUserRelation.

        return mapToAuctionView(savedAuction);
    }

    public AuctionView getAuctionById(UUID id) {
        log.info("Fetching auction with ID: {}", id);
        Auction auction = auctionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Auction with ID " + id + " not found."));
        return mapToAuctionView(auction);
    }
    
    public List<AuctionView> getAllAuctions() {
        log.info("Fetching all auctions");
        return auctionRepository.findAll().stream()
                .map(this::mapToAuctionView)
                .collect(Collectors.toList());
    }

    @Transactional
    public void cancelAuction(UUID id, Authentication authentication) {
        log.warn("Attempting to cancel auction with ID: {}", id);
        Auction auction = auctionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Auction with ID " + id + " not found."));
        
        // TODO: Add authorization check - only the auctioneer who created it can cancel.
        
        auction.setStatus("CANCELLED");
        auctionRepository.save(auction);
        log.info("Successfully cancelled auction with ID: {}", id);
    }

    public List<AuctionView> searchAuctions() {
        // TODO: Implement logic to find auctions, possibly with filters
        return null;
    }

    public void startAuction(UUID id, Authentication authentication) {
        // TODO: Implement logic to change auction status from SCHEDULED to ACTIVE
        // 1. Find auction.
        // 2. Check auth (Tier 1).
        // 3. Update status.
        // 4. Publish AUCTION_STARTED event to RabbitMQ for the BiddingEngine.
    }

    public Object getBidsForAuction(UUID id) {
        // TODO: This would communicate with the BiddingEngine to get a history of bids
        return null;
    }

    public Object getAuctionWinner(UUID id) {
        // TODO: This would communicate with the BiddingEngine to get the final winning bid
        return null;
    }

    public List<AuctionView> getMyAuctions(Authentication authentication) {
        // TODO: Implement logic to find auctions by auctioneerId from the auth principal
        return null;
    }

    private AuctionView mapToAuctionView(Auction auction) {
        return new AuctionView(
            auction.getId(),
            auction.getItemId(),
            auction.getAuctioneerId(),
            auction.getStartTime(),
            auction.getEndTime(),
            auction.getStatus()
        );
    }
}