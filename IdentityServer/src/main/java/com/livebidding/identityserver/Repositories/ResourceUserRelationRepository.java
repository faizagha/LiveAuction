package com.livebidding.identityserver.Repositories;

import com.livebidding.identityserver.Entities.ResourceUserRelation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface ResourceUserRelationRepository extends JpaRepository<ResourceUserRelation, UUID> {
}
