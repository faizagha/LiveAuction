package com.livebidding.auctionserver.RabbitMQ.Consumer;

import com.livebidding.auctionserver.RabbitMQ.Configurations.RabbitMQConfig;
import com.livebidding.auctionserver.Services.CacheService;
import com.livebidding.shared.DTOs.EventDtos.RoleUpdatedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;
@Service
@RequiredArgsConstructor
@Slf4j
public class IdentityEventConsumer {
    private final CacheService cacheService;
    @RabbitListener(queues = RabbitMQConfig.ROLE_UPDATED_QUEUE_AUCTION)
    public void handleRoleUpdatedEvent(RoleUpdatedEvent event) {
        log.warn("Received RoleUpdatedEvent. Evicting 'permissions' cache.");
        cacheService.evictAllPermissionCaches();
    }
}