package com.yiru.iosaas.service;

import com.yiru.iosaas.entity.LoginRequest;
import com.yiru.iosaas.entity.LoginResponse;

public interface LoginService {
    
    LoginResponse login(LoginRequest request);
    
    void logout(String token);
    
    boolean validateToken(String token);
    
}