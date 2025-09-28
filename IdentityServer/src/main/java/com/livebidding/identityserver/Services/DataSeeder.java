package com.livebidding.identityserver.Services;

import com.livebidding.identityserver.Entities.Permission;
import com.livebidding.identityserver.Entities.Role;
import com.livebidding.identityserver.Repositories.PermissionRepository;
import com.livebidding.identityserver.Repositories.RoleRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Optional;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataSeeder implements CommandLineRunner {

    private final RoleRepository roleRepository;
    private final PermissionRepository permissionRepository;

    @Override
    @Transactional // Ensures the whole method runs in a single database transaction
    public void run(String... args) throws Exception {
        log.info("Starting data seeding process...");

        // 1. Create all necessary permissions if they don't exist
        Permission createItem = createPermissionIfNotFound("ITEM_CREATE");
        Permission readItem = createPermissionIfNotFound("ITEM_READ");
        Permission updateItem = createPermissionIfNotFound("ITEM_UPDATE");
        Permission deleteItem = createPermissionIfNotFound("ITEM_DELETE");

        Permission createAuction = createPermissionIfNotFound("AUCTION_CREATE");
        Permission manageAuction = createPermissionIfNotFound("AUCTION_MANAGE");
        Permission bidOnAuction = createPermissionIfNotFound("AUCTION_BID");

        // 2. Create all necessary roles and assign permissions
        createRoleIfNotFound("ROLE_USER", bidOnAuction, readItem);
        createRoleIfNotFound("ROLE_ITEM_OWNER", createItem, readItem, updateItem, deleteItem);
        createRoleIfNotFound("ROLE_AUCTIONEER", createAuction, manageAuction, readItem);
        createRoleIfNotFound("ROLE_ADMIN", createItem, readItem, updateItem, deleteItem, createAuction, manageAuction, bidOnAuction);
        
        log.info("Data seeding process finished successfully.");
    }

    /**
     * Helper method to create a Permission if it doesn't already exist.
     * This makes the seeding process idempotent (safe to run multiple times).
     */
    @Transactional
    protected Permission createPermissionIfNotFound(String name) {
        Optional<Permission> permissionOpt = permissionRepository.findByName(name);
        if (permissionOpt.isEmpty()) {
            Permission newPermission = Permission.builder().name(name).build();
            return permissionRepository.save(newPermission);
        }
        return permissionOpt.get();
    }

    /**
     * Helper method to create a Role and assign permissions if the role doesn't exist.
     */
    @Transactional
    protected void createRoleIfNotFound(String name, Permission... permissions) {
        Optional<Role> roleOpt = roleRepository.findByName(name);
        if (roleOpt.isEmpty()) {
            Role newRole = Role.builder()
                .name(name)
                .permissions(new HashSet<>(Arrays.asList(permissions)))
                .build();
            roleRepository.save(newRole);
        }
    }
}