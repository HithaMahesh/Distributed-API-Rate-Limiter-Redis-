package com.hitha.flowguard.api.service;

import com.hitha.flowguard.api.dto.ApiKeyResponse;
import com.hitha.flowguard.api.entity.ApiKey;
import com.hitha.flowguard.api.repository.ApiKeyRepository;
import com.hitha.flowguard.ratelimit.algorithm.RateLimitAlgorithmType;
import com.hitha.flowguard.user.entity.User;
import com.hitha.flowguard.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.util.Base64;

@Service
@RequiredArgsConstructor
public class ApiKeyServiceImpl implements ApiKeyService {

    private final ApiKeyRepository apiKeyRepository;
    private final UserRepository userRepository;

    @Override
    public ApiKeyResponse generateApiKey(
            Long userId,
            RateLimitAlgorithmType algorithm
    ) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        String key;

        do {
            key = generateRandomKey();
        } while (apiKeyRepository.existsByApiKey(key));

        ApiKey apiKey = new ApiKey();

        apiKey.setApiKey(key);
        apiKey.setActive(true);
        apiKey.setUser(user);

        switch (algorithm) {

            case FIXED_WINDOW -> {
                apiKey.setRequestLimit(10);
                apiKey.setWindowSeconds(60);
            }

            case SLIDING_WINDOW -> {
                apiKey.setRequestLimit(10);
                apiKey.setWindowSeconds(60);
            }

            case TOKEN_BUCKET -> {
                apiKey.setBucketCapacity(10);
                apiKey.setRefillRate(2.0);
            }

            case LEAKY_BUCKET -> {
                apiKey.setBucketCapacity(10);
                apiKey.setLeakRate(2.0);
            }
        }

        ApiKey saved = apiKeyRepository.save(apiKey);

        return ApiKeyResponse.builder()
                .id(saved.getId())
                .apiKey(saved.getApiKey())
                .active(saved.isActive())
                .build();
    }

    private String generateRandomKey() {

        byte[] bytes = new byte[32];

        new SecureRandom().nextBytes(bytes);

        return Base64.getUrlEncoder()
                .withoutPadding()
                .encodeToString(bytes);
    }
}