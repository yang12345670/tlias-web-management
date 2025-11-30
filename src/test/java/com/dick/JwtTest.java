package com.dick;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class JwtTest {

    // 建议：定义一个足够长的秘钥字符串（>=32 字节）
    private static final String SECRET = "my-super-long-secret-key-for-jwt-256";
    private static final Key KEY = Keys.hmacShaKeyFor(SECRET.getBytes(StandardCharsets.UTF_8));

    /**
     * 生成 JWT
     */
    @Test
    public void testGenerateJWT() {
        Map<String, Object> dataMap = new HashMap<>();
        dataMap.put("id", 1);
        dataMap.put("username", "admin");

        String token = Jwts.builder()
                .addClaims(dataMap)
                .setExpiration(new Date(System.currentTimeMillis() + 3600 * 1000))
                .signWith(KEY, SignatureAlgorithm.HS256)
                .compact();

        System.out.println(token);
    }

    /**
     * 解析 JWT
     */
    @Test
    public void testParseJWT() {
        // 这里建议先用上面生成的 token 复制过来
        String token = "eyJhbGciOiJIUzI1NiJ9.eyJpZCI6MSwidXNlcm5hbWUiOiJhZG1pbiIsImV4cCI6MTc2Mzk2ODE4N30.-XXq2lq46gEz8PqwolwJDI3-88xtpLg2ys8URikssaQ";

        Claims claims = Jwts.parserBuilder()
                .setSigningKey(KEY)   // 使用同一个 Key
                .build()
                .parseClaimsJws(token)
                .getBody();

        System.out.println(claims);
    }
}
