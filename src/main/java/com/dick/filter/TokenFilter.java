package com.dick.filter;

import com.dick.utils.JwtUtils;
import io.jsonwebtoken.Claims;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;

@Slf4j
//@WebFilter("/*")
public class TokenFilter implements Filter {

    @Override
    public void doFilter(ServletRequest servletRequest,
                         ServletResponse servletResponse,
                         FilterChain filterChain) throws IOException, ServletException {

        HttpServletRequest request = (HttpServletRequest) servletRequest;
        HttpServletResponse response = (HttpServletResponse) servletResponse;

        // 1, 获取请求路径
        String uri = request.getRequestURI();
        log.info("拦截到请求: {}", uri);

        // 2, 判断是不是登录请求，如果路径包含 /login，说明是登录操作，放行
        if (uri.contains("/login")) {
            filterChain.doFilter(servletRequest, servletResponse);
            return;
        }

        // 3, 获取请求头的 token（约定前端把 token 放在请求头：token）
        String token = request.getHeader("token");
        log.info("请求头中的 token: {}", token);

        // 4, 判断 token 是否存在，如果不存在，返回 401
        if (token == null || token.isEmpty()) {
            log.warn("未登录，token 为空");
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.setContentType("application/json;charset=utf-8");
            response.getWriter().write("{\"code\":0,\"msg\":\"NOT_LOGIN\"}");
            return;
        }

        try {
            // 5, 校验令牌。如果校验失败会抛异常
            Claims claims = JwtUtils.parseJwt(token);
            log.info("令牌校验通过，用户信息: {}", claims);

            // （可选）把解析出来的用户信息放到 request，后面的 Controller 就能用
            request.setAttribute("claims", claims);

            // 6, 校验通过，放行
            filterChain.doFilter(servletRequest, servletResponse);
        } catch (Exception e) {
            log.warn("令牌校验失败: {}", e.getMessage());

            // 校验失败 -> 返回 401
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.setContentType("application/json;charset=utf-8");
            response.getWriter().write("{\"code\":0,\"msg\":\"INVALID_TOKEN\"}");
        }
    }
}

