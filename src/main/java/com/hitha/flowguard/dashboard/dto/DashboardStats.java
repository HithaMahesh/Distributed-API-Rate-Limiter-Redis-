package com.hitha.flowguard.dashboard.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class DashboardStats {

    private long totalKeys;

    private long activeKeys;

    private long algorithms;

    private long instances;

    private long totalUsers;

}