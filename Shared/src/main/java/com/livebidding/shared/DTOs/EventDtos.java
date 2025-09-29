package com.livebidding.shared.DTOs;

import java.io.Serializable;
import java.util.UUID;

public final class EventDtos {
    private EventDtos() {}

    /**
     * Published by ItemServer when a new item is created.
     * Consumed by IdentityServer to create the owner relationship.
     */
    public record ItemCreatedEvent(UUID itemId, UUID ownerId) implements Serializable {}

    /**
     * Published by AuctionServer when a new auction is created.
     * Consumed by IdentityServer to create the auctioneer relationship.
     */
    public record AuctionCreatedEvent(UUID auctionId, UUID auctioneerId, UUID itemId) implements Serializable {}

    /**
     * Published by IdentityServer when a user's roles change.
     * Consumed by all other services to invalidate their local caches.
     */
    public record RoleUpdatedEvent(UUID userId) implements Serializable {}
}