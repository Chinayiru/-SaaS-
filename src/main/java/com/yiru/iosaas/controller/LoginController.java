package com.yiru.iosaas.controller;

import com.yiru.iosaas.entity.LoginRequest;
import com.yiru.iosaas.entity.LoginResponse;
import com.yiru.iosaas.service.LoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;

@RestController
@RequestMapping("/api/auth")
public class LoginController {
    
    @Autowired
    private LoginService loginService;
    
    @PostMapping("/login")
    public LoginResponse login(@Valid @RequestBody LoginRequest request) {
        return loginService.login(request);
    }
    
    @PostMapping("/logout")
    public String logout(String token) {
        loginService.logout(token);
        return "登出成功";
    }
    
}