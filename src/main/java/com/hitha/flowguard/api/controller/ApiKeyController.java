package com.hitha.flowguard.api.controller;

import com.hitha.flowguard.api.dto.ApiKeyResponse;
import com.hitha.flowguard.api.service.ApiKeyService;
import com.hitha.flowguard.common.ApiResponse;
import com.hitha.flowguard.ratelimit.algorithm.RateLimitAlgorithmType;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/apikey")
@RequiredArgsConstructor
public class ApiKeyController {

    private final ApiKeyService apiKeyService;

    @PostMapping("/generate/{userId}")
    public ApiResponse<ApiKeyResponse> generateApiKey(@PathVariable Long userId) {

        ApiKeyResponse response = apiKeyService.generateApiKey(
                userId,
                RateLimitAlgorithmType.FIXED_WINDOW
        );

        return ApiResponse.<ApiKeyResponse>builder()
                .success(true)
                .message("API Key Generated Successfully")
                .data(response)
                .build();
    }
}