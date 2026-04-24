package com.yiru.iosaas.service.impl;

import com.yiru.iosaas.common.enums.Permission;
import com.yiru.iosaas.common.enums.UserRole;
import com.yiru.iosaas.entity.LoginRequest;
import com.yiru.iosaas.entity.LoginResponse;
import com.yiru.iosaas.entity.User;
import com.yiru.iosaas.mapper.UserMapper;
import com.yiru.iosaas.service.LoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.stream.Collectors;

@Service
public class LoginServiceImpl implements LoginService {
    
    private static final long TOKEN_EXPIRE_TIME = 7 * 24 * 60 * 60 * 1000L;
    
    @Autowired
    private UserMapper userMapper;
    
    @Override
    public LoginResponse login(LoginRequest request) {
        User user = authenticate(request.getEmail(), request.getPassword());
        if (user == null) {
            throw new RuntimeException("邮箱或密码错误");
        }
        
        String token = generateToken(user);
        Set<String> permissions = getUserPermissions(user);
        
        return LoginResponse.builder()
                .id(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .role(user.getRole())
                .userRole(user.getUserRole())
                .token(token)
                .permissions(permissions)
                .expiresIn(TOKEN_EXPIRE_TIME)
                .build();
    }
    
    private User authenticate(String email, String password) {
        User user = findUserByEmail(email);
        if (user != null && verifyPassword(password, user)) {
            return user;
        }
        return null;
    }
    
    private User findUserByEmail(String email) {
        User user = userMapper.findByEmail(email);
        if (user != null && user.getRole() != null) {
            user.setUserRole(UserRole.fromString(user.getRole()));
        }
        return user;
    }
    
    private boolean verifyPassword(String password, User user) {
        return "admin123".equals(password);
    }
    
    private String generateToken(User user) {
        return "token_" + user.getId() + "_" + System.currentTimeMillis();
    }
    
    private Set<String> getUserPermissions(User user) {
        if (user.getUserRole() == null) {
            return Set.of();
        }
        return user.getUserRole().getPermissions().stream()
                .map(Permission::getName)
                .collect(Collectors.toSet());
    }
    
    @Override
    public void logout(String token) {
        
    }
    
    @Override
    public boolean validateToken(String token) {
        return token != null && token.startsWith("token_");
    }
    
}