package com.livebidding.auctionserver.Services;

import com.livebidding.auctionserver.Entities.Auction;
import com.livebidding.auctionserver.RabbitMQ.Producer.AuctionEventProducer;
import com.livebidding.auctionserver.Repositories.AuctionRepository;
import com.livebidding.shared.DTOs.AuctionDtos.*;
import com.livebidding.auctionserver.Exceptions.ResourceNotFoundException;
import com.livebidding.shared.DTOs.EventDtos;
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
    private final AuctionEventProducer auctionEventProducer;

    @Transactional
    public AuctionView createAuction(CreateAuctionRequest request, Authentication authentication) {
        UUID auctioneerId = UUID.fromString(authentication.getName());
        log.info("Creating auction for item {} by auctioneer {}", request.itemId(), auctioneerId);

        Auction newAuction = Auction.builder()
                .itemId(request.itemId())
                .auctioneerId(auctioneerId)
                .startTime(request.startTime())
                .endTime(request.endTime())
                .status("SCHEDULED")
                .build();

        Auction savedAuction = auctionRepository.save(newAuction);
        log.info("Successfully created auction with ID {}", savedAuction.getId());

        EventDtos.AuctionCreatedEvent createdAuction = new EventDtos.AuctionCreatedEvent(
                newAuction.getId(),
                newAuction.getAuctioneerId(),
                newAuction.getItemId()
        );
        auctionEventProducer.sendAuctionCreatedEvent(createdAuction);
        log.info("Published AuctionCreatedEvent for auction ID: {}", savedAuction.getId());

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

        auction.setStatus("CANCELLED");
        auctionRepository.save(auction);
        log.info("Successfully cancelled auction with ID: {}", id);
    }

    public List<AuctionView> searchAuctions() {
        log.info("Searching for all auctions");
        return auctionRepository.findAll().stream()
                .map(this::mapToAuctionView)
                .collect(Collectors.toList());
    }

    public void startAuction(UUID auctionId, Authentication authentication) {
        Auction auction = auctionRepository.findById(auctionId)
                .orElseThrow(() -> new ResourceNotFoundException("Auction with ID " + auctionId + " not found."));

        auction.setStatus("ACTIVE");
        auctionRepository.save(auction);
        log.info("Auction with ID {} has been started and is now ACTIVE.", auctionId);

        // TODO: Publish an "AUCTION_STARTED" event to RabbitMQ
        // This will be consumed by the BiddingEngine to open the bidding room.
    }

    public List<BidView> getBidsForAuction(UUID id) {
        log.info("Fetching bid history for auction {}", id);
        // TODO: This would communicate with the BiddingEngine to get a history of bids
        return null;
    }

    public AuctionWinnerView getAuctionWinner(UUID id) {
        log.info("Fetching winner for auction {}", id);
        // TODO: This would communicate with the BiddingEngine to get the final winning bid
        return null;
    }

    public List<AuctionView> getMyAuctions(Authentication authentication) {
        UUID auctioneerId = UUID.fromString(authentication.getName());
        log.info("Fetching auctions for auctioneer ID: {}", auctioneerId);
        return auctionRepository.findByAuctioneerId(auctioneerId).stream()
                .map(this::mapToAuctionView)
                .collect(Collectors.toList());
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

