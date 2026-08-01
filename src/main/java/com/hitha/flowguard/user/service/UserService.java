package com.hitha.flowguard.user.service;

import com.hitha.flowguard.user.dto.LoginRequest;
import com.hitha.flowguard.user.dto.LoginResponse;
import com.hitha.flowguard.user.dto.RegisterRequest;
import com.hitha.flowguard.user.dto.UserResponse;

public interface UserService {

    UserResponse register(RegisterRequest request);

    LoginResponse login(LoginRequest request);

}