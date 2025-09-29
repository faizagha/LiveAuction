// AuctionRepository.java
package com.livebidding.auctionserver.Repositories;

import com.livebidding.auctionserver.Entities.Auction;
import io.micrometer.common.KeyValues;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface AuctionRepository extends JpaRepository<Auction, UUID> {
    List<Auction> findByAuctioneerId(UUID auctioneerId);
}