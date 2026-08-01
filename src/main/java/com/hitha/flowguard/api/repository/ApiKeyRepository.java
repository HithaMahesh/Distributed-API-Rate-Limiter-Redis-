package com.hitha.flowguard.api.repository;

import com.hitha.flowguard.api.entity.ApiKey;
import com.hitha.flowguard.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ApiKeyRepository extends JpaRepository<ApiKey, Long> {

    boolean existsByApiKey(String apiKey);

    Optional<ApiKey> findByApiKey(String apiKey);

    boolean existsByUser(User user);

    Optional<ApiKey> findByUser(User user);

    Optional<ApiKey> findByUserId(Long userId);

}