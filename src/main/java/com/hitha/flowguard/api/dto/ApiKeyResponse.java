package com.hitha.flowguard.api.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class ApiKeyResponse {

    private Long id;

    private String apiKey;

    private boolean active;
}