package com.hitha.flowguard.dashboard.dto;

import com.hitha.flowguard.ratelimit.algorithm.RateLimitAlgorithmType;
import lombok.Data;

@Data
public class GenerateKeyRequest {

    private Long userId;

    private RateLimitAlgorithmType algorithm;

}