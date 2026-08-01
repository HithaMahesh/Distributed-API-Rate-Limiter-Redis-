package com.hitha.flowguard.ratelimit.factory;

import com.hitha.flowguard.ratelimit.algorithm.FixedWindowAlgorithm;
import com.hitha.flowguard.ratelimit.algorithm.LeakyBucketAlgorithm;
import com.hitha.flowguard.ratelimit.algorithm.RateLimitAlgorithmType;
import com.hitha.flowguard.ratelimit.algorithm.RateLimitingAlgorithm;
import com.hitha.flowguard.ratelimit.algorithm.SlidingWindowAlgorithm;
import com.hitha.flowguard.ratelimit.algorithm.TokenBucketAlgorithm;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class RateLimiterFactory {

    private final FixedWindowAlgorithm fixedWindowAlgorithm;
    private final SlidingWindowAlgorithm slidingWindowAlgorithm;
    private final TokenBucketAlgorithm tokenBucketAlgorithm;
    private final LeakyBucketAlgorithm leakyBucketAlgorithm;

    public RateLimitingAlgorithm getAlgorithm(RateLimitAlgorithmType type) {

        return switch (type) {

            case FIXED_WINDOW -> fixedWindowAlgorithm;

            case SLIDING_WINDOW -> slidingWindowAlgorithm;

            case TOKEN_BUCKET -> tokenBucketAlgorithm;

            case LEAKY_BUCKET -> leakyBucketAlgorithm;

        };
    }
}