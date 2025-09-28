// Auction.java
package com.livebidding.auctionserver.Entities;

import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;
import java.util.UUID;
import org.hibernate.annotations.GenericGenerator;

@Entity
@Table(name = "auctions")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Auction {
    @Id
    @GeneratedValue(generator = "UUID")
    @GenericGenerator(name = "UUID", strategy = "org.hibernate.id.UUIDGenerator")
    private UUID id;
    
    @Column(nullable = false)
    private UUID itemId;

    @Column(nullable = false)
    private UUID auctioneerId;

    @Column(nullable = false)
    private Instant startTime;
    
    private Instant endTime;
    
    private String status; // e.g., SCHEDULED, ACTIVE, FINISHED
}