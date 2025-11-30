package com.dick.utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;
import java.util.Map;

public class JwtUtils {

    // 和测试类中保持一致的秘钥（长度 >= 32 字节）
    private static final String SECRET = "my-super-long-secret-key-for-jwt-256";
    private static final Key KEY = Keys.hmacShaKeyFor(SECRET.getBytes(StandardCharsets.UTF_8));

    // 过期时间：12 小时（单位：毫秒）
    private static final long EXPIRATION_TIME = 12 * 60 * 60 * 1000L;

    /**
     * 生成 JWT 令牌
     *
     * @param claims 自定义载荷（例如：id、username 等）
     * @return 生成的 JWT 字符串
     */
    public static String generateJwt(Map<String, Object> claims) {
        Date now = new Date();
        Date expireDate = new Date(now.getTime() + EXPIRATION_TIME);

        return Jwts.builder()
                .addClaims(claims)              // 自定义数据
                .setExpiration(expireDate)      // 设置过期时间：12 小时
                .signWith(KEY, SignatureAlgorithm.HS256) // 指定签名算法和秘钥
                .compact();
    }

    /**
     * 解析 JWT 令牌
     *
     * @param token JWT 字符串
     * @return 解析得到的 Claims（里面包含自定义数据和标准字段）
     */
    public static Claims parseJwt(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(KEY)   // 使用同一把秘钥
                .build()
                .parseClaimsJws(token)
                .getBody();
    }
}
