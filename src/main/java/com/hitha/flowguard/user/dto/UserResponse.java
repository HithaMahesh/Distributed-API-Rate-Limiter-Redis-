package com.hitha.flowguard.user.dto;

import com.hitha.flowguard.user.entity.Plan;
import com.hitha.flowguard.user.entity.Role;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UserResponse {

    private Long id;

    private String name;

    private String email;

    private Role role;

    private Plan plan;
}