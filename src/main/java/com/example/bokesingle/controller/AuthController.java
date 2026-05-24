package com.example.bokesingle.controller;

import com.example.bokesingle.config.JwtUtil;
import com.example.bokesingle.entity.User;
import com.example.bokesingle.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@Tag(name = "用户认证",description = "用户注册和登录接口")
public class AuthController {
    @Autowired
    private UserService userService;
    @Autowired
    private JwtUtil jwtUtil;
    @Operation(description = "用户注册")
    @PostMapping("/register")
    public String register(@RequestParam String username, @RequestParam String password, @RequestParam String email) {
        userService.register(username, password, email);
        return "注册成功";
    }
    @Operation(description = "用户登录")
    @PostMapping("/login")
    public String login(@RequestParam String username, @RequestParam String password) {
        User user = userService.login(username, password);
        System.out.println("登陆成功");
        return jwtUtil.generateToken(user.getId());

    }
}
