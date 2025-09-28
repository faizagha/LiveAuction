package com.livebidding.identityserver.Entities;

import jakarta.persistence.*;
import lombok.*;
import java.util.UUID;
import org.hibernate.annotations.GenericGenerator;

@Entity
@Table(name = "resource_user_relations")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ResourceUserRelation {
    @Id
    @GeneratedValue(generator = "UUID")
    @GenericGenerator(name = "UUID", strategy = "org.hibernate.id.UUIDGenerator")
    private UUID id;

    @Column(nullable = false)
    private UUID resourceId; // e.g., an Item ID or Auction ID

    @Column(nullable = false)
    private UUID userId;

    @ManyToOne(optional = false)
    @JoinColumn(name = "role_id", nullable = false)
    private Role role;
}
