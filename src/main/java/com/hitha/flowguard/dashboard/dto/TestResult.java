package com.hitha.flowguard.dashboard.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class TestResult {

    private int status;

    private String algorithm;

    private String message;

    private Integer remainingRequests;

}