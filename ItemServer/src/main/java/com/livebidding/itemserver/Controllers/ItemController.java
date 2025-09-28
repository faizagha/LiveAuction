package com.livebidding.itemserver.Controllers;

import com.livebidding.itemserver.Services.ItemService;
import com.livebidding.shared.DTOs.ItemDtos.*;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/items")
@RequiredArgsConstructor
public class ItemController {

    private final ItemService itemService;

    // --- Core CRUD ---
    @PostMapping
    public ResponseEntity<ItemView> createItem(@Valid @RequestBody CreateItemRequest request, Authentication authentication) {
        ItemView newItem = itemService.createItem(request, authentication);
        return new ResponseEntity<>(newItem, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ItemView> getItemById(@PathVariable UUID id) {
        ItemView item = itemService.getItemById(id);
        return ResponseEntity.ok(item);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ItemView> updateItem(@PathVariable UUID id, @Valid @RequestBody CreateItemRequest request, Authentication authentication) {
        ItemView updatedItem = itemService.updateItem(id, request, authentication);
        return ResponseEntity.ok(updatedItem);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteItem(@PathVariable UUID id, Authentication authentication) {
        itemService.deleteItem(id, authentication);
        return ResponseEntity.noContent().build();
    }

    // --- Business Logic Endpoints ---
    @GetMapping("/my-items")
    public ResponseEntity<List<ItemView>> getMyItems(Authentication authentication) {
        List<ItemView> items = itemService.getMyItems(authentication);
        return ResponseEntity.ok(items);
    }

    @GetMapping("/marketplace")
    public ResponseEntity<List<ItemView>> getMarketplaceItems() {
        // In a real app, we'd add @RequestParam for filtering and pagination
        List<ItemView> items = itemService.getMarketplaceItems();
        return ResponseEntity.ok(items);
    }

    @PostMapping("/{id}/claim")
    public ResponseEntity<Void> claimItem(@PathVariable UUID id, Authentication authentication) {
        itemService.claimItem(id, authentication);
        return ResponseEntity.ok().build();
    }
}