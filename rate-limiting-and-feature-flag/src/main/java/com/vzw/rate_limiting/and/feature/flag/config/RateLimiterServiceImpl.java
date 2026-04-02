package com.vzw.rate_limiting.and.feature.flag.config;

import io.github.bucket4j.Bandwidth;
import io.github.bucket4j.Bucket;
import io.github.bucket4j.BucketConfiguration;
import io.github.bucket4j.Refill;
import io.github.bucket4j.distributed.proxy.ProxyManager;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Duration;
@Service
@RequiredArgsConstructor
public class RateLimiterServiceImpl implements RateLimiterService {

    private final ProxyManager<byte[]> proxyManager;

    @Override
    public boolean allow(String key, int limit, int durationSeconds) {

        byte[] keyBytes = key.getBytes();

        BucketConfiguration config = BucketConfiguration.builder()
                .addLimit(Bandwidth.classic(limit,
                        Refill.greedy(limit, Duration.ofSeconds(durationSeconds))))
                .build();

        Bucket bucket = proxyManager.builder()
                .build(keyBytes, () -> config);

        return bucket.tryConsume(1);
    }
}