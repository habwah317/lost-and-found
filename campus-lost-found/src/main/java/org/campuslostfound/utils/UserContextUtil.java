package org.campuslostfound.utils;

import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;
import org.campuslostfound.pojo.User;

public class UserContextUtil {

    // 从请求头 token 解析出当前登录用户
    public static User getCurrentUser(HttpServletRequest request) {
        String token = request.getHeader("token");
        Claims claims = JwtUtils.parseJWT(token);

        User user = new User();
        user.setId((Integer) claims.get("id"));
        user.setPhone((String) claims.get("phone"));
        user.setName((String) claims.get("name"));
        return user;
    }
}