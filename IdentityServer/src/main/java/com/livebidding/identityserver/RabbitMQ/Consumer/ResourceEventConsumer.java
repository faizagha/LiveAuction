package com.livebidding.identityserver.RabbitMQ.Consumer;

import com.livebidding.identityserver.RabbitMQ.Configurations.RabbitMQConfig;
import com.livebidding.identityserver.Services.AuthorizationService;
import com.livebidding.shared.DTOs.EventDtos.AuctionCreatedEvent;
import com.livebidding.shared.DTOs.EventDtos.ItemCreatedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;
@Service
@RequiredArgsConstructor
@Slf4j
class ResourceEventConsumer {
    private final AuthorizationService authorizationService;

    @RabbitListener(queues = RabbitMQConfig.ITEM_CREATED_QUEUE)
    public void handleItemCreatedEvent(ItemCreatedEvent event) {
        log.info("Received ItemCreatedEvent for item ID: {}", event.itemId());
        authorizationService.createOwnerRelationship(event.itemId(), event.ownerId());
    }

    @RabbitListener(queues = RabbitMQConfig.AUCTION_CREATED_QUEUE)
    public void handleAuctionCreatedEvent(AuctionCreatedEvent event) {
        log.info("Received AuctionCreatedEvent for auction ID: {}", event.auctionId());
        authorizationService.createAuctioneerRelationship(event.auctionId(), event.auctioneerId());
    }
}