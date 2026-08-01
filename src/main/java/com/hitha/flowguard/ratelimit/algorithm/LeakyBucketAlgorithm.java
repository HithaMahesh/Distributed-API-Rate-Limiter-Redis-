package com.hitha.flowguard.ratelimit.algorithm;

import com.hitha.flowguard.api.entity.ApiKey;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class LeakyBucketAlgorithm implements RateLimitingAlgorithm {

    private final StringRedisTemplate redisTemplate;

    @Override
    public boolean allowRequest(ApiKey apiKey) {

        System.out.println("Using Leaky Bucket");

        int capacity = apiKey.getBucketCapacity();
        double leakRate = apiKey.getLeakRate();

        String waterKey = "leaky_bucket:water:" + apiKey.getApiKey();
        String timeKey = "leaky_bucket:time:" + apiKey.getApiKey();

        long now = System.currentTimeMillis();

        String waterValue = redisTemplate.opsForValue().get(waterKey);
        String lastTimeValue = redisTemplate.opsForValue().get(timeKey);

        double water;
        long lastLeakTime;

        if (waterValue == null || lastTimeValue == null) {

            water = 0;
            lastLeakTime = now;

        } else {

            water = Double.parseDouble(waterValue);
            lastLeakTime = Long.parseLong(lastTimeValue);

            double secondsPassed = (now - lastLeakTime) / 1000.0;

            water = Math.max(
                    0,
                    water - secondsPassed * leakRate
            );
        }

        if (water >= capacity) {

            redisTemplate.opsForValue().set(waterKey, String.valueOf(water));
            redisTemplate.opsForValue().set(timeKey, String.valueOf(now));

            return false;
        }

        water++;

        redisTemplate.opsForValue().set(waterKey, String.valueOf(water));
        redisTemplate.opsForValue().set(timeKey, String.valueOf(now));

        return true;
    }

    @Override
    public int getRemainingRequests(ApiKey apiKey) {

        int capacity = apiKey.getBucketCapacity();
        double leakRate = apiKey.getLeakRate();

        String waterKey = "leaky_bucket:water:" + apiKey.getApiKey();
        String timeKey = "leaky_bucket:time:" + apiKey.getApiKey();

        long now = System.currentTimeMillis();

        String waterValue = redisTemplate.opsForValue().get(waterKey);
        String lastTimeValue = redisTemplate.opsForValue().get(timeKey);

        double water;

        if (waterValue == null || lastTimeValue == null) {

            water = 0;

        } else {

            water = Double.parseDouble(waterValue);
            long lastLeakTime = Long.parseLong(lastTimeValue);

            double secondsPassed = (now - lastLeakTime) / 1000.0;

            water = Math.max(
                    0,
                    water - secondsPassed * leakRate
            );
        }

        return Math.max(0, capacity - (int) Math.ceil(water));
    }
}