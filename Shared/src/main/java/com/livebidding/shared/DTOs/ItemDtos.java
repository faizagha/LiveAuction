package com.livebidding.shared.DTOs;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.util.UUID;

public final class ItemDtos {
    private ItemDtos() {}
    
    public record CreateItemRequest(
        @NotBlank(message = "Item name cannot be blank")
        String name,
        
        String description,
        
        @NotNull(message = "Starting price is required")
        @Positive(message = "Starting price must be positive")
        Double startingPrice
    ) {}
    
    public record ItemView(UUID id, UUID ownerId, String name, String description, double startingPrice) {}
}