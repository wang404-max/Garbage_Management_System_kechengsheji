package com.hkd.controller;

import com.hkd.domain.User;
import com.hkd.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController()
public class RegisterController {
    @Autowired
    private UserService userService;
    
    @PostMapping("/register")
    public Map<String, Object> register(@RequestBody Map<String, String> params, HttpSession session) {
        Map<String, Object> result = new HashMap<>();
        try {
            String username = params.get("username");
            String password = params.get("password");
            String captcha = params.get("captcha");
            
            // 验证输入
            if (username == null || username.trim().isEmpty()) {
                result.put("success", false);
                result.put("message", "用户名不能为空！");
                return result;
            }
            
            if (password == null || password.trim().isEmpty()) {
                result.put("success", false);
                result.put("message", "密码不能为空！");
                return result;
            }
            
            // 验证验证码
            String sessionCaptcha = (String) session.getAttribute("captcha");
            if (sessionCaptcha == null || !sessionCaptcha.equalsIgnoreCase(captcha)) {
                result.put("success", false);
                result.put("message", "验证码错误！");
                return result;
            }
            
            User user = new User();
            user.setUsername(username.trim());
            user.setPassword(password);
            user.setRole("user"); // 默认角色
            
            String message = userService.registerUser(user);
            if (message.contains("成功")) {
                result.put("success", true);
                result.put("message", message);
                // 清除验证码
                session.removeAttribute("captcha");
            } else {
                result.put("success", false);
                result.put("message", message);
            }
        } catch (Exception e) {
            // 捕获所有异常，避免返回500错误
            result.put("success", false);
            result.put("message", e.getMessage() != null ? e.getMessage() : "注册失败，请重试！");
            e.printStackTrace(); // 打印异常信息到控制台，便于调试
        }
        return result;
    }
}
