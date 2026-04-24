package com.yiru.iosaas.entity;

import com.yiru.iosaas.common.enums.UserRole;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LoginResponse {
    
    private Long id;
    private String name;
    private String email;
    private String role;
    private UserRole userRole;
    private String token;
    private Set<String> permissions;
    private Long expiresIn;
    
}