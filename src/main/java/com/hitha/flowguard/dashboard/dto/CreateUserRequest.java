package com.hitha.flowguard.dashboard.dto;

import com.hitha.flowguard.user.entity.Plan;
import lombok.Data;

@Data
public class CreateUserRequest {

    private String name;

    private String email;

    private String password;

    private Plan plan;

}