package com.hitha.flowguard.user.controller;

import com.hitha.flowguard.common.ApiResponse;
import com.hitha.flowguard.user.dto.LoginRequest;
import com.hitha.flowguard.user.dto.LoginResponse;
import com.hitha.flowguard.user.dto.RegisterRequest;
import com.hitha.flowguard.user.dto.UserResponse;
import com.hitha.flowguard.user.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("/register")
    public ApiResponse<UserResponse> register(@Valid @RequestBody RegisterRequest request) {

        UserResponse response = userService.register(request);

        return ApiResponse.<UserResponse>builder()
                .success(true)
                .message("User Registered Successfully")
                .data(response)
                .build();
    }

    @PostMapping("/login")
    public ApiResponse<LoginResponse> login(@Valid @RequestBody LoginRequest request) {

        LoginResponse response = userService.login(request);

        return ApiResponse.<LoginResponse>builder()
                .success(true)
                .message("Login Successful")
                .data(response)
                .build();
    }
}