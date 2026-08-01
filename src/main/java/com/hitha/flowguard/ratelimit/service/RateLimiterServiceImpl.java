package com.hitha.flowguard.ratelimit.service;

import com.hitha.flowguard.api.entity.ApiKey;
import com.hitha.flowguard.ratelimit.algorithm.RateLimitAlgorithmType;
import com.hitha.flowguard.ratelimit.factory.RateLimiterFactory;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RateLimiterServiceImpl
        implements RateLimiterService {

    private final RateLimiterFactory factory;

    @Override
    public boolean isAllowed(
            ApiKey apiKey,
            RateLimitAlgorithmType algorithm
    ) {

        return factory
                .getAlgorithm(algorithm)
                .allowRequest(apiKey);

    }

}