// AuctionRepository.java
package com.livebidding.auctionserver.Repositories;

import com.livebidding.auctionserver.Entities.Auction;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface AuctionRepository extends JpaRepository<Auction, UUID> {}