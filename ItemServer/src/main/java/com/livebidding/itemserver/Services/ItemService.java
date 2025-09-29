package com.livebidding.itemserver.Services;

import com.livebidding.itemserver.Entities.Item;
import com.livebidding.itemserver.RabbitMQ.Producer.ItemEventProducer;
import com.livebidding.itemserver.Repositories.ItemRepository;
import com.livebidding.shared.DTOs.EventDtos;
import com.livebidding.shared.DTOs.ItemDtos.*;
import com.livebidding.itemserver.Exceptions.ResourceNotFoundException;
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
public class ItemService {

    private final ItemRepository itemRepository;
    private final ItemEventProducer itemEventProducer;

    @Transactional
    public ItemView createItem(CreateItemRequest request, Authentication authentication) {
        UUID ownerId = UUID.fromString(authentication.getName());
        log.info("Creating item '{}' for user {}", request.name(), ownerId);

        Item newItem = Item.builder()
                .ownerId(ownerId)
                .name(request.name())
                .description(request.description())
                .startingPrice(request.startingPrice())
                .build();

        Item savedItem = itemRepository.save(newItem);
        log.info("Successfully created item with ID {}", savedItem.getId());

        EventDtos.ItemCreatedEvent itemCreatedEvent = new EventDtos.ItemCreatedEvent(
                savedItem.getId(),
                savedItem.getOwnerId()
        );
        itemEventProducer.sendItemCreatedEvent(itemCreatedEvent);

        return mapToItemView(savedItem);
    }

    public List<ItemView> getAllItems() {
        log.info("Fetching all items");
        return itemRepository.findAll().stream()
                .map(this::mapToItemView)
                .collect(Collectors.toList());
    }

    public ItemView getItemById(UUID id) {
        log.info("Fetching item by ID: {}", id);
        Item item = itemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Item with ID " + id + " not found."));
        return mapToItemView(item);
    }

    @Transactional
    public ItemView updateItem(UUID id, CreateItemRequest request, Authentication authentication) {
        log.info("Updating item with ID: {}", id);
        Item item = itemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Item with ID " + id + " not found."));

        // TODO: Add authorization check - only the item owner should be able to update.

        item.setName(request.name());
        item.setDescription(request.description());
        item.setStartingPrice(request.startingPrice());

        Item updatedItem = itemRepository.save(item);
        log.info("Successfully updated item with ID: {}", id);
        return mapToItemView(updatedItem);
    }

    @Transactional
    public void deleteItem(UUID id, Authentication authentication) {
        log.info("Deleting item with ID: {}", id);
        Item item = itemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Item with ID " + id + " not found."));

        // TODO: Add authorization check - only the item owner can delete.

        itemRepository.delete(item);
        log.info("Successfully deleted item with ID: {}", id);
    }

    public List<ItemView> getMyItems(Authentication authentication) {
        UUID userId = UUID.fromString(authentication.getName());
        List<Item> itemsOfUser = itemRepository.findByOwnerId(userId);
        return itemsOfUser.stream()
                .map(item -> new ItemView(
                        item.getId(),
                        item.getOwnerId(),
                        item.getName(),
                        item.getDescription(),
                        item.getStartingPrice()
                ))
                .toList();
    }

    public List<ItemView> getMarketplaceItems() {
        // TODO: Implement logic to find items with status 'AVAILABLE'
        return null;
    }

    public void claimItem(UUID id, Authentication authentication) {
        // TODO: Implement logic to change item status to 'CLAIMED'
        // 1. Find the item by ID.
        // 2. Check if it's AVAILABLE.
        // 3. Update status and set the auctioneerId from the authentication principal.
        // 4. Save the item.
    }

    private ItemView mapToItemView(Item item) {
        return new ItemView(
                item.getId(),
                item.getOwnerId(),
                item.getName(),
                item.getDescription(),
                item.getStartingPrice()
        );
    }
}