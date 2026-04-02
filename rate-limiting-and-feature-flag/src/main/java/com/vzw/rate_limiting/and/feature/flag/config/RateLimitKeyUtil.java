package com.vzw.rate_limiting.and.feature.flag.config;

public class RateLimitKeyUtil {

    public static String buildKey(String userId, String endpoint) {
        return userId + ":" + endpoint;
    }
}
