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
@RequestMapping("/api/user")
public class UserController {
    @Autowired
    private UserService userService;

    @GetMapping("/info")
    public Map<String, Object> getUserInfo(HttpSession session) {
        Map<String, Object> result = new HashMap<>();
        User user = (User) session.getAttribute("currentUser");
        if (user != null) {
            // 不返回密码
            User userInfo = userService.getBuId(user.getId());
            userInfo.setPassword(null);
            result.put("success", true);
            result.put("data", userInfo);
        } else {
            result.put("success", false);
            result.put("message", "用户未登录");
        }
        return result;
    }

    @PostMapping("/update")
    public Map<String, Object> updateUser(@RequestBody User user, HttpSession session) {
        Map<String, Object> result = new HashMap<>();
        User currentUser = (User) session.getAttribute("currentUser");
        if (currentUser == null) {
            result.put("success", false);
            result.put("message", "用户未登录");
            return result;
        }
        
        user.setId(currentUser.getId());
        if (userService.updateUser(user)) {
            // 更新session中的用户信息
            User updatedUser = userService.getBuId(user.getId());
            session.setAttribute("currentUser", updatedUser);
            updatedUser.setPassword(null);
            result.put("success", true);
            result.put("message", "更新成功");
            result.put("data", updatedUser);
        } else {
            result.put("success", false);
            result.put("message", "更新失败");
        }
        return result;
    }

    @PostMapping("/resetPassword")
    public Map<String, Object> resetPassword(@RequestBody Map<String, String> params, HttpSession session) {
        Map<String, Object> result = new HashMap<>();
        User currentUser = (User) session.getAttribute("currentUser");
        if (currentUser == null) {
            result.put("success", false);
            result.put("message", "用户未登录");
            return result;
        }

        String oldPassword = params.get("oldPassword");
        String newPassword = params.get("newPassword");

        // 验证旧密码
        User user = userService.getBuId(currentUser.getId());
        if (!PasswordUtil.checkPassword(oldPassword, user.getPassword())) {
            result.put("success", false);
            result.put("message", "旧密码错误");
            return result;
        }

        // 更新密码
        user.setPassword(PasswordUtil.encryptPassword(newPassword));
        if (userService.updateUser(user)) {
            result.put("success", true);
            result.put("message", "密码修改成功");
        } else {
            result.put("success", false);
            result.put("message", "密码修改失败");
        }
        return result;
    }

    @GetMapping("/logout")
    public Map<String, Object> logout(HttpSession session) {
        session.invalidate();
        Map<String, Object> result = new HashMap<>();
        result.put("success", true);
        result.put("message", "退出成功");
        return result;
    }
}

