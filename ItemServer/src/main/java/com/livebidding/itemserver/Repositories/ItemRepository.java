// ItemRepository.java
package com.livebidding.itemserver.Repositories;

import com.livebidding.itemserver.Entities.Item;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ItemRepository extends JpaRepository<Item, UUID> {
    boolean existsByIdAndOwnerId(UUID itemId, UUID userId);

    List<Item> findByOwnerId(UUID userId);
}