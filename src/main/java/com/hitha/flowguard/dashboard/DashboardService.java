package com.hitha.flowguard.dashboard;

import com.hitha.flowguard.api.entity.ApiKey;
import com.hitha.flowguard.dashboard.dto.DashboardStats;

import java.util.List;

public interface DashboardService {

    List<ApiKey> getAllKeys();

    DashboardStats getStats();

}