package com.livebidding.identityserver.RabbitMQ.Producer;

import com.livebidding.identityserver.RabbitMQ.Configurations.RabbitMQConfig;
import com.livebidding.shared.DTOs.EventDtos.RoleUpdatedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;
@Service
@RequiredArgsConstructor
@Slf4j
class IdentityEventProducer {
    private final RabbitTemplate rabbitTemplate;

    public void sendRoleUpdatedEvent(RoleUpdatedEvent event) {
        log.warn("Publishing RoleUpdatedEvent for user ID: {}", event.userId());
        rabbitTemplate.convertAndSend(
                RabbitMQConfig.IDENTITY_EVENTS_EXCHANGE,
                RabbitMQConfig.ROLE_UPDATED_ROUTING_KEY,
                event
        );
    }
}