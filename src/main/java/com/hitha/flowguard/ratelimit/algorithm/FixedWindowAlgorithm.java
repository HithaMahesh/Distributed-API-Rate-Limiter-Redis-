package com.hitha.flowguard.ratelimit.algorithm;

import com.hitha.flowguard.api.entity.ApiKey;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;

import java.time.Duration;

@Component
@RequiredArgsConstructor
public class FixedWindowAlgorithm implements RateLimitingAlgorithm {

    private final StringRedisTemplate redisTemplate;

    @Override
    public boolean allowRequest(ApiKey apiKey) {

        System.out.println("Using Fixed Window");

        int limit = apiKey.getRequestLimit();
        int window = apiKey.getWindowSeconds();

        String redisKey = "fixed_window:" + apiKey.getApiKey();

        Long count = redisTemplate.opsForValue().increment(redisKey);

        if (count == null) {
            return false;
        }

        if (count == 1) {
            redisTemplate.expire(redisKey, Duration.ofSeconds(window));
        }

        return count <= limit;
    }

    @Override
    public int getRemainingRequests(ApiKey apiKey) {

        String redisKey = "fixed_window:" + apiKey.getApiKey();

        String value = redisTemplate.opsForValue().get(redisKey);

        int count = value == null ? 0 : Integer.parseInt(value);

        return Math.max(
                apiKey.getRequestLimit() - count,
                0
        );
    }

}