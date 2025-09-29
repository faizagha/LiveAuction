package com.livebidding.auctionserver.Services;

import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class CacheService {

    @CacheEvict(value = "permissions", allEntries = true)
    public void evictAllPermissionCaches() {
        log.info("All entries evicted from the 'permissions' cache.");
    }
}
