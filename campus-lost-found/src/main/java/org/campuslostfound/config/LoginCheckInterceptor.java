package org.campuslostfound.config;

import com.alibaba.fastjson.JSON;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.campuslostfound.pojo.Result;
import org.campuslostfound.utils.JwtUtils;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
@Slf4j
public class LoginCheckInterceptor implements HandlerInterceptor {

    // 白名单（就加最后这一行！）
    private static final String[] WHITE_LIST = {
            "/api/user/login",
            "/api/lost/list",
            "/api/found/list",
            "/api/lost/detail/",
            "/api/found/detail/",
            "/api/ai/recognize",
            "/api/file/upload",
            "/api/images/",
            "/error" // 新增：放行错误页请求
    };

    @Override
    public boolean preHandle(HttpServletRequest req, HttpServletResponse res, Object handler) throws Exception {
        String url = req.getRequestURI();
        log.info("请求URL：{}", url);

        // 1. 白名单接口，直接放行
        for (String path : WHITE_LIST) {
            if (url.contains(path)) {
                log.info("白名单接口，放行");
                return true;
            }
        }

        // 2. 非白名单 → 严格校验JWT（保留你的核心逻辑）
        String jwt = req.getHeader("token");
        if (!StringUtils.hasLength(jwt)) {
            log.info("请求头token为空，未登录");
            res.setContentType("application/json;charset=utf-8");
            res.getWriter().write(JSON.toJSONString(Result.error("NOT_LOGIN")));
            return false;
        }

        // 3. 解析JWT
        try {
            JwtUtils.parseJWT(jwt);
            log.info("JWT校验通过，放行");
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            log.info("JWT解析失败，无效令牌");
            res.setContentType("application/json;charset=utf-8");
            res.getWriter().write(JSON.toJSONString(Result.error("NOT_LOGIN")));
            return false;
        }
    }

    // 无用的空方法，精简代码
    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler, org.springframework.web.servlet.ModelAndView modelAndView) throws Exception {}
    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {}
}