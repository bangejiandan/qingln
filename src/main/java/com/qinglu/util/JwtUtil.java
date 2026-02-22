package com.qinglu.util;

import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTCreationException;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.auth0.jwt.interfaces.DecodedJWT;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.Date;

/**
 * JWT工具类
 * 
 * @author qinglu
 * @since 2024-08-30
 */
@Slf4j
@Component
public class JwtUtil {

    @Value("${jwt.secret}")
    private String secret;

    @Value("${jwt.expiration}")
    private Long expiration;

    /**
     * 生成JWT token
     *
     * @param userId 用户ID
     * @param username 用户名
     * @return JWT token
     */
    public String generateToken(Long userId, String username) {
        try {
            // 使用HMAC256算法和密钥创建加密算法实例
            Algorithm algorithm = Algorithm.HMAC256(secret);
            // 计算token过期时间
            Date expiryDate = new Date(System.currentTimeMillis() + expiration * 1000);

            // 构建并签名JWT token
            return JWT.create()
                    .withSubject(username)
                    .withClaim("userId", userId)
                    .withClaim("username", username)
                    .withIssuedAt(new Date())
                    .withExpiresAt(expiryDate)
                    .withIssuer("qinglu")
                    .sign(algorithm);
        } catch (JWTCreationException e) {
            log.error("JWT token生成失败", e);
            throw new RuntimeException("JWT token生成失败", e);
        }
    }


    /**
     * 验证JWT token
     * 
     * @param token JWT token
     * @return 解码后的JWT
     */
    public DecodedJWT verifyToken(String token) {
        try {
            Algorithm algorithm = Algorithm.HMAC256(secret);
            JWTVerifier verifier = JWT.require(algorithm)
                    .withIssuer("qinglu")
                    .build();
            return verifier.verify(token);
        } catch (JWTVerificationException e) {
            log.error("JWT token验证失败: {}", e.getMessage());
            throw new RuntimeException("JWT token验证失败", e);
        }
    }

    /**
     * 从token中获取用户ID
     * 
     * @param token JWT token
     * @return 用户ID
     */
    public Long getUserIdFromToken(String token) {
        DecodedJWT decodedJWT = verifyToken(token);
        return decodedJWT.getClaim("userId").asLong();
    }

    /**
     * 从token中获取用户名
     * 
     * @param token JWT token
     * @return 用户名
     */
    public String getUsernameFromToken(String token) {
        DecodedJWT decodedJWT = verifyToken(token);
        return decodedJWT.getClaim("username").asString();
    }

    /**
     * 检查token是否过期
     * 
     * @param token JWT token
     * @return 是否过期
     */
    public boolean isTokenExpired(String token) {
        try {
            DecodedJWT decodedJWT = verifyToken(token);
            return decodedJWT.getExpiresAt().before(new Date());
        } catch (Exception e) {
            return true;
        }
    }

    /**
     * 刷新token
     * 
     * @param token 旧token
     * @return 新token
     */
    public String refreshToken(String token) {
        DecodedJWT decodedJWT = verifyToken(token);
        Long userId = decodedJWT.getClaim("userId").asLong();
        String username = decodedJWT.getClaim("username").asString();
        return generateToken(userId, username);
    }
}