package com.dick.interceptor;

import com.dick.utils.JwtUtils;
import io.jsonwebtoken.Claims;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Slf4j
@Component
public class TokenInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler) throws Exception {

        // 1. 获取请求路径
        String uri = request.getRequestURI();
        log.info("拦截到请求: {}", uri);

        // 2. 登录请求，直接放行
        if (uri.contains("/login")) {
            return true;
        }

        // 3. 从请求头获取 token
        String token = request.getHeader("token");
        log.info("请求头中的 token: {}", token);

        // 4. token 不存在，返回 401
        if (token == null || token.isEmpty()) {
            log.warn("未登录，token 为空");
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.setContentType("application/json;charset=utf-8");
            response.getWriter().write("{\"code\":0,\"msg\":\"NOT_LOGIN\"}");
            return false; // 中止后续 Controller 执行
        }

        try {
            // 5. 校验令牌
            Claims claims = JwtUtils.parseJwt(token);
            log.info("令牌校验通过，用户信息: {}", claims);

            // 可选：把用户信息放到 request，后面 Controller 可以拿
            request.setAttribute("claims", claims);

            // 6. 校验通过，放行
            return true;
        } catch (Exception e) {
            log.warn("令牌校验失败: {}", e.getMessage());
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.setContentType("application/json;charset=utf-8");
            response.getWriter().write("{\"code\":0,\"msg\":\"INVALID_TOKEN\"}");
            return false;
        }
    }
}

