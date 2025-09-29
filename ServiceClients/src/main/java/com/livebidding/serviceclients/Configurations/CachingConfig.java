package com.livebidding.serviceclients.Configurations;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Configuration;

import java.util.UUID;

@Configuration
@EnableCaching
public class CachingConfig {
    @CacheEvict(value = "permissions", allEntries = true)
    public void evictCachesForUser(UUID userId) {
    }
}