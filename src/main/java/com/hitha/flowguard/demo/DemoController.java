package com.hitha.flowguard.demo;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {

    @Value("${server.port}")
    private String port;

    @Value("${server.instance}")
    private String instance;

    @GetMapping("/api/v1/demo")
    public String demo(
            @RequestHeader("X-API-Key") String apiKey
    ) {

        return """
Request Allowed ✓

Welcome to FlowGuard

Instance = %s
Port = %s
""".formatted(
        instance,
        port
);
    }
}