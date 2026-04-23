package org.campuslostfound.controller;

import org.campuslostfound.pojo.Result;
import org.campuslostfound.pojo.User;
import org.campuslostfound.service.UserService;
import org.campuslostfound.utils.JwtUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/user")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // 手机号 + 密码 登录 → 返回 JWT
    @PostMapping("/login")
    public Result login(String phone, String password) {
        User user = userService.login(phone, password);
        if (user == null) {
            return Result.error("手机号或密码错误");
        }

        // 生成 JWT 令牌（存入用户id/phone）
        Map<String, Object> claims = new HashMap<>();
        claims.put("id", user.getId());
        claims.put("phone", user.getPhone());
        claims.put("name",user.getName());
        String token = JwtUtils.generateJwt(claims);

        return Result.success("登录成功", token);
    }
}