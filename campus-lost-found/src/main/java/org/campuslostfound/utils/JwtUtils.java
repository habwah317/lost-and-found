package org.campuslostfound.utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;
import javax.crypto.SecretKey;
import java.util.Date;
import java.util.Map;

@Component
public class JwtUtils {

    // ====================== 修复点：换成 ≥32位的安全密钥 ======================
    private static final String signKey = "campus_lost_found_2025_secure_key_32bytes";
    // 过期时间 12小时
    private static final Long expire = 43200000L;

    // 生成符合规范的密钥
    private static SecretKey getKey() {
        return Keys.hmacShaKeyFor(signKey.getBytes());
    }

    /**
     * 生成JWT令牌（方法名不变，兼容登录接口）
     */
    public static String generateJwt(Map<String, Object> claims){
        return Jwts.builder()
                .addClaims(claims)
                .signWith(getKey())
                .setExpiration(new Date(System.currentTimeMillis() + expire))
                .compact();
    }

    /**
     * 解析JWT令牌（方法名不变，完美兼容你的拦截器）
     */
    public static Claims parseJWT(String jwt){
        return Jwts.parserBuilder()
                .setSigningKey(getKey())
                .build()
                .parseClaimsJws(jwt)
                .getBody();
    }
}