package com.yiru.iosaas.enums;

import java.util.Set;
import java.util.Collections;
import java.util.HashSet;

public enum UserRole {
    ADMIN("管理员", Set.of(
        Permission.USER_READ,
        Permission.USER_WRITE,
        Permission.USER_DELETE,
        Permission.DATA_READ,
        Permission.DATA_WRITE,
        Permission.DATA_DELETE,
        Permission.SYS_CONFIG,
        Permission.SYS_MONITOR
    )),
    USER("普通用户", Set.of(
        Permission.USER_READ,
        Permission.DATA_READ,
        Permission.DATA_WRITE
    )),
    GUEST("访客", Set.of(
        Permission.USER_READ,
        Permission.DATA_READ
    ));
    
    private final String description;
    private final Set<Permission> permissions;
    
    UserRole(String description, Set<Permission> permissions) {
        this.description = description;
        this.permissions = Collections.unmodifiableSet(new HashSet<>(permissions));
    }
    
    public String getDescription() {
        return description;
    }
    
    public Set<Permission> getPermissions() {
        return permissions;
    }
    
    public boolean hasPermission(Permission permission) {
        return permissions.contains(permission);
    }
    
    public static UserRole fromString(String role) {
        for (UserRole userRole : UserRole.values()) {
            if (userRole.name().equalsIgnoreCase(role)) {
                return userRole;
            }
        }
        throw new IllegalArgumentException("Unknown role: " + role);
    }
}