package com.livebidding.itemserver.Controllers;

import com.livebidding.itemserver.Services.ItemService;
import com.livebidding.shared.DTOs.ItemDtos.*;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/items")
@RequiredArgsConstructor
@EnableMethodSecurity // IMPORTANT: This annotation activates @PreAuthorize
public class ItemController {

    private final ItemService itemService;

    /**
     * Creates a new item for the authenticated user.
     */
    @PostMapping
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<ItemView> createItem(@Valid @RequestBody CreateItemRequest request, Authentication authentication) {
        ItemView newItem = itemService.createItem(request, authentication);
        return new ResponseEntity<>(newItem, HttpStatus.CREATED);
    }

    /**
     * Retrieves the public details of a single item.
     * This endpoint is public and requires no authentication.
     */
    @GetMapping("/{id}")
    public ResponseEntity<ItemView> getItemById(@PathVariable UUID id) {
        ItemView item = itemService.getItemById(id);
        return ResponseEntity.ok(item);
    }

    /**
     * Updates an existing item.
     * Only the owner of the item can perform this action.
     */
    @PutMapping("/{id}")
    @PreAuthorize("@projectSecurity.isItemOwner(authentication, #id)")
    public ResponseEntity<ItemView> updateItem(@PathVariable UUID id, @Valid @RequestBody CreateItemRequest request, Authentication authentication) {
        ItemView updatedItem = itemService.updateItem(id, request, authentication);
        return ResponseEntity.ok(updatedItem);
    }

    /**
     * Deletes an item.
     * Only the owner of the item can perform this action.
     */
    @DeleteMapping("/{id}")
    @PreAuthorize("@projectSecurity.isItemOwner(authentication, #id)")
    public ResponseEntity<Void> deleteItem(@PathVariable UUID id, Authentication authentication) {
        itemService.deleteItem(id, authentication);
        return ResponseEntity.noContent().build();
    }

    /**
     * Retrieves all items belonging to the currently authenticated user.
     */
    @GetMapping("/my-items")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<List<ItemView>> getMyItems(Authentication authentication) {
        List<ItemView> items = itemService.getMyItems(authentication);
        return ResponseEntity.ok(items);
    }

    /**
     * Retrieves available items for auctioneers to browse.
     */
    @GetMapping("/marketplace")
    @PreAuthorize("hasAuthority('ROLE_AUCTIONEER')")
    public ResponseEntity<List<ItemView>> getMarketplaceItems() {
        List<ItemView> items = itemService.getMarketplaceItems();
        return ResponseEntity.ok(items);
    }

    /**
     * Allows an auctioneer to claim an item to create an auction for it.
     */
    @PostMapping("/{id}/claim")
    @PreAuthorize("hasAuthority('ROLE_AUCTIONEER')")
    public ResponseEntity<Void> claimItem(@PathVariable UUID id, Authentication authentication) {
        itemService.claimItem(id, authentication);
        return ResponseEntity.ok().build();
    }
}