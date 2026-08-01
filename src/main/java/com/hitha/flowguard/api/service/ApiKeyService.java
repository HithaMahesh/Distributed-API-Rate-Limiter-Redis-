package com.hitha.flowguard.api.service;

import com.hitha.flowguard.api.dto.ApiKeyResponse;
import com.hitha.flowguard.ratelimit.algorithm.RateLimitAlgorithmType;

public interface ApiKeyService {

    ApiKeyResponse generateApiKey(
            Long userId,
            RateLimitAlgorithmType algorithm
    );

}