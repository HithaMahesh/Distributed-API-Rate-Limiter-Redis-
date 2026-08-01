package com.hitha.flowguard.ratelimit.filter;

import com.hitha.flowguard.api.entity.ApiKey;
import com.hitha.flowguard.api.repository.ApiKeyRepository;
import com.hitha.flowguard.ratelimit.algorithm.RateLimitAlgorithmType;
import com.hitha.flowguard.ratelimit.service.RateLimiterService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import org.springframework.beans.factory.annotation.Value;

@Component
@RequiredArgsConstructor
public class RateLimitFilter extends OncePerRequestFilter {

    private final ApiKeyRepository apiKeyRepository;
    private final RateLimiterService rateLimiterService;

    @Value("${server.instance}")
    private String instance;

  @Value("${server.port}")
   private String port;

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain
    ) throws ServletException, IOException {

        String path = request.getRequestURI();

        if (path.startsWith("/api/v1/users")
                || path.startsWith("/api/v1/apikey")
                || path.startsWith("/dashboard")) {

            filterChain.doFilter(request, response);
            return;
        }

        String apiKeyHeader =
                request.getHeader("X-API-Key");

        if (apiKeyHeader == null || apiKeyHeader.isBlank()) {

            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.getWriter().write("API Key Missing");
            return;

        }

        ApiKey apiKey =
                apiKeyRepository.findByApiKey(apiKeyHeader)
                        .orElse(null);

        if (apiKey == null || !apiKey.isActive()) {

            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.getWriter().write("Invalid API Key");
            return;

        }

        String algorithmHeader =
                request.getHeader("X-Rate-Limit-Algorithm");

        if (algorithmHeader == null) {

            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.getWriter().write("Algorithm Missing");
            return;

        }

        RateLimitAlgorithmType algorithm =
                RateLimitAlgorithmType.valueOf(algorithmHeader);

        boolean allowed =
                rateLimiterService.isAllowed(
                        apiKey,
                        algorithm
                );

        if (!allowed) {
            response.setStatus(429);
            response.getWriter().write(
        "Rate Limit Exceeded\n\n" +
        "Instance = " + instance +
        "\nPort = " + port
                );
        return;
        }

        filterChain.doFilter(request, response);

    }

}