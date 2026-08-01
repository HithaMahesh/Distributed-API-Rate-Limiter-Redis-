package com.hitha.flowguard.ratelimit.algorithm;

import com.hitha.flowguard.api.entity.ApiKey;

public interface RateLimitingAlgorithm {

    boolean allowRequest(ApiKey apiKey);

    int getRemainingRequests(ApiKey apiKey);

}