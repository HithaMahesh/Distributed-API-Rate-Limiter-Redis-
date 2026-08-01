package com.hitha.flowguard.ratelimit.algorithm;

import com.hitha.flowguard.api.entity.ApiKey;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class SlidingWindowAlgorithm implements RateLimitingAlgorithm {

    private final StringRedisTemplate redisTemplate;

    @Override
    public boolean allowRequest(ApiKey apiKey) {

        System.out.println("Using Sliding Window");

        String redisKey = "sliding_window:" + apiKey.getApiKey();

        int limit = apiKey.getRequestLimit();
        int window = apiKey.getWindowSeconds();

        long now = System.currentTimeMillis();
        long windowStart = now - (window * 1000L);

        redisTemplate.opsForZSet().removeRangeByScore(
                redisKey,
                0,
                windowStart
        );

        Long count = redisTemplate.opsForZSet().zCard(redisKey);

        if (count != null && count >= limit) {
            return false;
        }

        redisTemplate.opsForZSet().add(
                redisKey,
                String.valueOf(now),
                now
        );

        return true;
    }

    @Override
    public int getRemainingRequests(ApiKey apiKey) {

        String redisKey = "sliding_window:" + apiKey.getApiKey();

        int window = apiKey.getWindowSeconds();

        long now = System.currentTimeMillis();
        long windowStart = now - (window * 1000L);

        redisTemplate.opsForZSet().removeRangeByScore(
                redisKey,
                0,
                windowStart
        );

        Long count = redisTemplate.opsForZSet().zCard(redisKey);

        if (count == null) {
            count = 0L;
        }

        return Math.max(
                apiKey.getRequestLimit() - count.intValue(),
                0
        );
    }
}