package com.example.bokesingle.config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.ArrayList;

//JWT 过滤器
@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    @Autowired
    private JwtUtil jwtUtil;

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {
        String token = request.getHeader("Authorization");

        System.out.println("=== JWT Filter 执行 ===");
        System.out.println("请求路径: " + request.getRequestURI());
        System.out.println("Authorization Header: " + token);

        if (token != null && token.startsWith("Bearer ")) {
            try {
                String actualToken = token.substring(7);
                System.out.println("实际 Token: " + actualToken);
                Long userId = jwtUtil.getUserIdFromToken(actualToken);
                System.out.println("解析出的 userId: " + userId);

                UsernamePasswordAuthenticationToken authentication =
                        new UsernamePasswordAuthenticationToken(userId, null, new ArrayList<>());
                SecurityContextHolder.getContext().setAuthentication(authentication);
                System.out.println("认证信息已设置到 SecurityContext");
            } catch (Exception e) {
                System.out.println("Token 解析失败: " + e.getMessage());
                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                response.getWriter().write("Invalid token");
                return;
            }
        } else {
            System.out.println("没有有效的 Authorization Header");
        }

        filterChain.doFilter(request, response);
    }
}

