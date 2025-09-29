package com.livebidding.auctionserver.RabbitMQ.Producer;

import com.livebidding.auctionserver.RabbitMQ.Configurations.RabbitMQConfig;
import com.livebidding.shared.DTOs.EventDtos.AuctionCreatedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;
@Service
@RequiredArgsConstructor
@Slf4j
public class AuctionEventProducer {
    private final RabbitTemplate rabbitTemplate;
    public void sendAuctionCreatedEvent(AuctionCreatedEvent event) {
        log.info("Publishing AuctionCreatedEvent for auction ID: {}", event.auctionId());
        rabbitTemplate.convertAndSend(RabbitMQConfig.RESOURCE_EVENTS_EXCHANGE, RabbitMQConfig.AUCTION_CREATED_ROUTING_KEY, event);
    }
}