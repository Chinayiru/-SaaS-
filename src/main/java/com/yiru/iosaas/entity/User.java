package com.yiru.iosaas.entity;

import com.yiru.iosaas.common.enums.UserRole;
import com.yiru.iosaas.common.enums.Permission;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
public class User {
    private Long id;
    private String name;
    private String email;
    private String role;
    private UserRole userRole;
    
    public void setUserRole(UserRole userRole) {
        this.userRole = userRole;
        this.role = userRole != null ? userRole.name() : null;
    }
    
    public void setRole(String role) {
        this.role = role;
        this.userRole = UserRole.fromString(role);
    }
    
    // 便捷方法
    public boolean isAdmin() {
        return UserRole.ADMIN == userRole;
    }
    
    public boolean isUser() {
        return UserRole.USER == userRole;
    }
    
    public boolean isGuest() {
        return UserRole.GUEST == userRole;
    }
    
    public boolean hasPermission(Permission permission) {
        return userRole != null && userRole.hasPermission(permission);
    }

}