package com.springbootstartertemplate.config;

import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.cache.concurrent.ConcurrentMapCacheManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * In-memory cache using ConcurrentMapCacheManager (no eviction / TTL).
 * TODO: Replace with Caffeine or Redis for production use when eviction is needed.
 * TODO: Add project-specific cache names to the constructor.
 */
@Configuration
@EnableCaching
public class CachingConfig {

    @Bean
    public CacheManager cacheManager() {
        return new ConcurrentMapCacheManager("defaultCache");
    }
}
