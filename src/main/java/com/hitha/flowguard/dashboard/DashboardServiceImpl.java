package com.hitha.flowguard.dashboard;

import com.hitha.flowguard.api.entity.ApiKey;
import com.hitha.flowguard.api.repository.ApiKeyRepository;
import com.hitha.flowguard.dashboard.dto.DashboardStats;
import com.hitha.flowguard.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DashboardServiceImpl implements DashboardService {

    private final ApiKeyRepository apiKeyRepository;
    private final UserRepository userRepository;

    @Override
    public List<ApiKey> getAllKeys() {
        return apiKeyRepository.findAll();
    }

    @Override
    public DashboardStats getStats() {

        long totalKeys = apiKeyRepository.count();

        long activeKeys = apiKeyRepository.findAll()
                .stream()
                .filter(ApiKey::isActive)
                .count();

        return new DashboardStats(
                totalKeys,
                activeKeys,
                4,
                3,
                userRepository.count()
        );
    }
}