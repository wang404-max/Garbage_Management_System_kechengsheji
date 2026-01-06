package com.hkd.interceptor;

import com.hkd.domain.User;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.servlet.HandlerInterceptor;

public class LoginInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("currentUser");
        
        String requestURI = request.getRequestURI();
        
        // 如果是API请求且需要登录，检查用户是否登录
        if (requestURI.contains("/api/")) {
            // 检查是否访问管理员接口
            boolean isAdminApi = requestURI.contains("/admin/") || 
                                requestURI.contains("/statistics") ||
                                requestURI.contains("/disposal/records/all") ||
                                requestURI.contains("/feedback/all") ||
                                requestURI.contains("/waste/category") ||
                                requestURI.contains("/waste/info/add") ||
                                requestURI.contains("/waste/info/update") ||
                                requestURI.contains("/admin/user") ||
                                (requestURI.contains("/waste/info/") && requestURI.matches(".*/waste/info/\\d+"));
            
            if (user == null) {
                response.setContentType("application/json;charset=utf-8");
                response.setCharacterEncoding("UTF-8");
                response.getWriter().write("{\"success\":false,\"message\":\"请先登录！\"}");
                return false;
            }
            
            // 如果是管理员接口，检查权限
            if (isAdminApi && !"admin".equals(user.getRole())) {
                response.setContentType("application/json;charset=utf-8");
                response.setCharacterEncoding("UTF-8");
                response.getWriter().write("{\"success\":false,\"message\":\"权限不足，需要管理员权限！\"}");
                return false;
            }
        }
        
        return true;
    }
}
