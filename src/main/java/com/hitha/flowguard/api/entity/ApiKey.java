package com.hitha.flowguard.api.entity;


import com.hitha.flowguard.common.entity.BaseEntity;

import com.hitha.flowguard.user.entity.User;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "api_keys")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ApiKey extends BaseEntity {

    @Column(unique = true, nullable = false)
    private String apiKey;

    @Column(nullable = false)
    private boolean active;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    
    private Integer requestLimit;

private Integer windowSeconds;

private Integer bucketCapacity;

private Double refillRate;

private Double leakRate;
}
