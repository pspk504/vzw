package com.vzw.rate_limiting.and.feature.flag.config;

public interface RateLimiterService {
    boolean allow(String key, int limit, int durationSeconds);
}
