package com.livebidding.itemserver.RabbitMQ.Producer;

import com.livebidding.itemserver.RabbitMQ.Configurations.RabbitMQConfig;
import com.livebidding.shared.DTOs.EventDtos.ItemCreatedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;
@Service
@RequiredArgsConstructor
@Slf4j
public class ItemEventProducer {
    private final RabbitTemplate rabbitTemplate;
    public void sendItemCreatedEvent(ItemCreatedEvent event) {
        log.info("Publishing ItemCreatedEvent for item ID: {}", event.itemId());
        rabbitTemplate.convertAndSend(RabbitMQConfig.RESOURCE_EVENTS_EXCHANGE, RabbitMQConfig.ITEM_CREATED_ROUTING_KEY, event);
    }
}