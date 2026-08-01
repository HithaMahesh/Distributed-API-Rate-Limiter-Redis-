package com.hitha.flowguard.ratelimit.service;

import com.hitha.flowguard.api.entity.ApiKey;
import com.hitha.flowguard.ratelimit.algorithm.RateLimitAlgorithmType;

public interface RateLimiterService {

    boolean isAllowed(
            ApiKey apiKey,
            RateLimitAlgorithmType algorithm
    );

}