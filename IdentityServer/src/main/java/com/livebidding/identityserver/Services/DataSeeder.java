package com.livebidding.identityserver.Services;

import com.livebidding.identityserver.Entities.Permission;
import com.livebidding.identityserver.Entities.Role;
import com.livebidding.identityserver.Repositories.PermissionRepository;
import com.livebidding.identityserver.Repositories.RoleRepository;
import com.livebidding.shared.Constants.PermissionConstants;
import com.livebidding.shared.Constants.RoleConstants;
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
    @Transactional
    public void run(String... args) throws Exception {
        log.info("Starting data seeding process for roles and permissions...");

        // --- 1. Create all necessary permissions if they don't exist ---
        Permission itemCreate = createPermissionIfNotFound(PermissionConstants.ITEM_CREATE);
        Permission itemReadPublic = createPermissionIfNotFound(PermissionConstants.ITEM_READ_PUBLIC);
        Permission itemUpdateOwn = createPermissionIfNotFound(PermissionConstants.ITEM_UPDATE_OWN);
        Permission itemDeleteOwn = createPermissionIfNotFound(PermissionConstants.ITEM_DELETE_OWN);
        Permission itemClaim = createPermissionIfNotFound(PermissionConstants.ITEM_CLAIM);
        Permission auctionCreate = createPermissionIfNotFound(PermissionConstants.AUCTION_CREATE);
        Permission auctionReadPublic = createPermissionIfNotFound(PermissionConstants.AUCTION_READ_PUBLIC);
        Permission auctionManageLifecycle = createPermissionIfNotFound(PermissionConstants.AUCTION_MANAGE_LIFECYCLE);
        Permission auctionCancelOwn = createPermissionIfNotFound(PermissionConstants.AUCTION_CANCEL_OWN);
        Permission bidPlace = createPermissionIfNotFound(PermissionConstants.BID_PLACE);
        Permission itemManageAuction = createPermissionIfNotFound(PermissionConstants.ITEM_MANAGE_AUCTION);
        Permission platformManageContent = createPermissionIfNotFound(PermissionConstants.PLATFORM_MANAGE_CONTENT);
        Permission platformManageUsers = createPermissionIfNotFound(PermissionConstants.PLATFORM_MANAGE_USERS);

        // --- 2. Create all necessary roles and assign permissions ---

        // A basic user can view content and place bids.
        createRoleIfNotFound(RoleConstants.ROLE_USER,
                itemReadPublic, auctionReadPublic, bidPlace);

        // An item owner can do everything a user can, plus manage their own items.
        createRoleIfNotFound(RoleConstants.ROLE_ITEM_OWNER,
                itemReadPublic, auctionReadPublic, bidPlace,
                itemCreate, itemUpdateOwn, itemDeleteOwn, itemManageAuction);

        // An auctioneer can do everything a user can, plus manage auctions.
        createRoleIfNotFound(RoleConstants.ROLE_AUCTIONEER,
                itemReadPublic, auctionReadPublic, bidPlace,
                itemClaim, auctionCreate, auctionManageLifecycle, auctionCancelOwn);

        // A moderator can manage platform content.
        createRoleIfNotFound(RoleConstants.ROLE_MODERATOR,
                platformManageContent);

        // An admin can do everything.
        createRoleIfNotFound(RoleConstants.ROLE_ADMIN,
                itemCreate, itemReadPublic, itemUpdateOwn, itemDeleteOwn, itemClaim,
                auctionCreate, auctionReadPublic, auctionManageLifecycle, auctionCancelOwn,
                bidPlace, itemManageAuction, platformManageContent, platformManageUsers);

        log.info("Data seeding process finished successfully.");
    }

    @Transactional
    protected Permission createPermissionIfNotFound(String name) {
        Optional<Permission> permissionOpt = permissionRepository.findByName(name);
        if (permissionOpt.isEmpty()) {
            Permission newPermission = Permission.builder().name(name).build();
            return permissionRepository.save(newPermission);
        }
        return permissionOpt.get();
    }

    @Transactional
    protected void createRoleIfNotFound(String name, Permission... permissions) {
        Optional<Role> roleOpt = roleRepository.findByName(name);
        if (roleOpt.isEmpty()) {
            Role newRole = Role.builder()
                    .name(name)
                    .permissions(new HashSet<>(Arrays.asList(permissions)))
                    .build();
            roleRepository.save(newRole);
            log.info("Created role: {}", name);
        }
    }
}
