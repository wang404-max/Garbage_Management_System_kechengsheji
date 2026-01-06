package com.hkd.controller;

import com.hkd.domain.User;
import com.hkd.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin/user")
public class AdminUserController {
    @Autowired
    private UserService userService;

    /**
     * 获取所有用户列表
     */
    @GetMapping("/list")
    public Map<String, Object> getAllUsers(HttpSession session) {
        Map<String, Object> result = new HashMap<>();
        User currentUser = (User) session.getAttribute("currentUser");
        
        if (currentUser == null || !"admin".equals(currentUser.getRole())) {
            result.put("success", false);
            result.put("message", "权限不足，需要管理员权限！");
            return result;
        }
        
        try {
            List<User> users = userService.getall();
            // 不返回密码
            users.forEach(user -> user.setPassword(null));
            result.put("success", true);
            result.put("data", users);
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "获取用户列表失败：" + e.getMessage());
        }
        return result;
    }

    /**
     * 更新用户角色和状态
     */
    @PostMapping("/update")
    public Map<String, Object> updateUser(@RequestBody Map<String, Object> params, HttpSession session) {
        Map<String, Object> result = new HashMap<>();
        User currentUser = (User) session.getAttribute("currentUser");
        
        if (currentUser == null || !"admin".equals(currentUser.getRole())) {
            result.put("success", false);
            result.put("message", "权限不足，需要管理员权限！");
            return result;
        }
        
        try {
            Integer userId = (Integer) params.get("userId");
            String role = (String) params.get("role");
            Integer status = (Integer) params.get("status");
            
            if (userId == null) {
                result.put("success", false);
                result.put("message", "用户ID不能为空！");
                return result;
            }
            
            User user = userService.getBuId(userId);
            if (user == null) {
                result.put("success", false);
                result.put("message", "用户不存在！");
                return result;
            }
            
            // 不允许禁用当前登录的管理员
            if (userId == currentUser.getId() && status != null && status == 0) {
                result.put("success", false);
                result.put("message", "不能禁用当前登录的管理员账号！");
                return result;
            }
            
            if (role != null) {
                user.setRole(role);
            }
            if (status != null) {
                user.setStatus(status);
            }
            
            if (userService.updateUserRoleAndStatus(user)) {
                result.put("success", true);
                result.put("message", "更新成功！");
            } else {
                result.put("success", false);
                result.put("message", "更新失败！");
            }
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "更新失败：" + e.getMessage());
        }
        return result;
    }

    /**
     * 重置用户密码（固定重置为123456，保证用户数据安全）
     */
    @PostMapping("/resetPassword")
    public Map<String, Object> resetPassword(@RequestBody Map<String, Object> params, HttpSession session) {
        Map<String, Object> result = new HashMap<>();
        User currentUser = (User) session.getAttribute("currentUser");
        
        if (currentUser == null || !"admin".equals(currentUser.getRole())) {
            result.put("success", false);
            result.put("message", "权限不足，需要管理员权限！");
            return result;
        }
        
        try {
            Integer userId = (Integer) params.get("userId");
            
            if (userId == null) {
                result.put("success", false);
                result.put("message", "用户ID不能为空！");
                return result;
            }
            
            // 固定重置为 "123456"，不允许管理员自定义密码，保证用户数据安全
            String defaultPassword = "123456";
            
            if (userService.resetUserPassword(userId, defaultPassword)) {
                result.put("success", true);
                result.put("message", "密码重置成功！新密码已重置为：123456");
            } else {
                result.put("success", false);
                result.put("message", "密码重置失败！");
            }
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "密码重置失败：" + e.getMessage());
        }
        return result;
    }
}

