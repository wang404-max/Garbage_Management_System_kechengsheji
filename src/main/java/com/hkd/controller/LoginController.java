package com.hkd.controller;

import com.hkd.domain.User;
import com.hkd.service.UserService;
import com.hkd.util.PasswordUtil;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
public class LoginController {
    @Autowired
    private UserService userService;
    
    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody Map<String, String> params, HttpSession session) throws Exception {
        Map<String, Object> result = new HashMap<>();
        String username = params.get("username");
        String password = params.get("password");
        String captcha = params.get("captcha");
        
        // 验证验证码
        String sessionCaptcha = (String) session.getAttribute("captcha");
        if (sessionCaptcha == null || !sessionCaptcha.equalsIgnoreCase(captcha)) {
            result.put("success", false);
            result.put("message", "验证码错误！");
            return result;
        }
        
        User user = new User();
        user.setUsername(username);
        user.setPassword(password);
        
        User user1 = userService.getBuName(username);
        if(user1 == null){
            result.put("success", false);
            result.put("message", "用户不存在！");
            return result;
        }
        
        // 检查用户状态（status=0表示禁用）
        if(user1.getStatus() == 0){
            result.put("success", false);
            result.put("message", "账户已被禁用！");
            result.put("disabled", true);
            return result;
        }
        
        if(PasswordUtil.checkPassword(password, user1.getPassword())){
            session.setAttribute("currentUser", user1);
            user1.setPassword(null); // 不返回密码
            result.put("success", true);
            result.put("message", "登录成功！");
            result.put("data", user1);
            // 清除验证码
            session.removeAttribute("captcha");
        } else {
            result.put("success", false);
            result.put("message", "密码错误，登录失败！");
        }
        return result;
    }
}
