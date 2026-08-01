package com.hitha.flowguard.ratelimit.algorithm;

public enum RateLimitAlgorithmType {

    FIXED_WINDOW,
    SLIDING_WINDOW,
    TOKEN_BUCKET,
    LEAKY_BUCKET

}