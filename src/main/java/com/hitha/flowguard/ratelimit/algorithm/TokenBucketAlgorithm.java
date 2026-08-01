package com.hitha.flowguard.ratelimit.algorithm;

import com.hitha.flowguard.api.entity.ApiKey;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class TokenBucketAlgorithm implements RateLimitingAlgorithm {

    private final StringRedisTemplate redisTemplate;

    @Override
    public boolean allowRequest(ApiKey apiKey) {

        System.out.println("Using Token Bucket");

        int capacity = apiKey.getBucketCapacity();
        double refillRate = apiKey.getRefillRate();

        String tokenKey = "token_bucket:tokens:" + apiKey.getApiKey();
        String timeKey = "token_bucket:time:" + apiKey.getApiKey();

        long now = System.currentTimeMillis();

        String tokenValue = redisTemplate.opsForValue().get(tokenKey);
        String lastTimeValue = redisTemplate.opsForValue().get(timeKey);

        double tokens;
        long lastRefillTime;

        if (tokenValue == null || lastTimeValue == null) {

            tokens = capacity;
            lastRefillTime = now;

        } else {

            tokens = Double.parseDouble(tokenValue);
            lastRefillTime = Long.parseLong(lastTimeValue);

            double secondsPassed = (now - lastRefillTime) / 1000.0;

            tokens = Math.min(
                    capacity,
                    tokens + secondsPassed * refillRate
            );
        }

        if (tokens < 1) {

            redisTemplate.opsForValue().set(tokenKey, String.valueOf(tokens));
            redisTemplate.opsForValue().set(timeKey, String.valueOf(now));

            return false;
        }

        tokens--;

        redisTemplate.opsForValue().set(tokenKey, String.valueOf(tokens));
        redisTemplate.opsForValue().set(timeKey, String.valueOf(now));

        return true;
    }

    @Override
    public int getRemainingRequests(ApiKey apiKey) {

        int capacity = apiKey.getBucketCapacity();
        double refillRate = apiKey.getRefillRate();

        String tokenKey = "token_bucket:tokens:" + apiKey.getApiKey();
        String timeKey = "token_bucket:time:" + apiKey.getApiKey();

        long now = System.currentTimeMillis();

        String tokenValue = redisTemplate.opsForValue().get(tokenKey);
        String lastTimeValue = redisTemplate.opsForValue().get(timeKey);

        double tokens;

        if (tokenValue == null || lastTimeValue == null) {

            tokens = capacity;

        } else {

            tokens = Double.parseDouble(tokenValue);
            long lastRefillTime = Long.parseLong(lastTimeValue);

            double secondsPassed = (now - lastRefillTime) / 1000.0;

            tokens = Math.min(
                    capacity,
                    tokens + secondsPassed * refillRate
            );
        }

        return (int) Math.floor(tokens);
    }
}