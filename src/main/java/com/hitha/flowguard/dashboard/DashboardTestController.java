package com.hitha.flowguard.dashboard;

import com.hitha.flowguard.api.entity.ApiKey;
import com.hitha.flowguard.api.repository.ApiKeyRepository;
import com.hitha.flowguard.ratelimit.algorithm.RateLimitAlgorithmType;
import com.hitha.flowguard.user.entity.User;
import com.hitha.flowguard.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequiredArgsConstructor
public class DashboardTestController {

    private final UserRepository userRepository;
    private final ApiKeyRepository apiKeyRepository;
    private final StringRedisTemplate redisTemplate;

    @GetMapping("/dashboard/api-key/{userId}")
    public Map<String,Object> getApiKey(
            @PathVariable Long userId
    ){

        User user = userRepository.findById(userId)
                .orElseThrow();

        ApiKey apiKey = apiKeyRepository.findByUser(user)
                .orElseThrow();

        return Map.of(
                "apiKey", apiKey.getApiKey(),
                "plan", user.getPlan().name()
        );

    }

    @PostMapping("/dashboard/reset/{userId}")
public void reset(
        @PathVariable Long userId,
        @RequestParam RateLimitAlgorithmType algorithm
){

    User user = userRepository.findById(userId)
            .orElseThrow();

    ApiKey apiKey = apiKeyRepository.findByUser(user)
            .orElseThrow();

    String key = apiKey.getApiKey();

    switch (algorithm){

        case FIXED_WINDOW -> {

            redisTemplate.delete("fixed_window:" + key);

        }

        case SLIDING_WINDOW -> {

            redisTemplate.delete("sliding_window:" + key);

        }

        case TOKEN_BUCKET -> {

            redisTemplate.delete("token_bucket:tokens:" + key);
            redisTemplate.delete("token_bucket:time:" + key);

        }

        case LEAKY_BUCKET -> {

            redisTemplate.delete("leaky_bucket:water:" + key);
            redisTemplate.delete("leaky_bucket:time:" + key);

        }

    }

}

}