package com.hkd.controller;

import com.hkd.domain.FeedBack;
import com.hkd.domain.User;
import com.hkd.service.FeedBackService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/feedback")
public class FeedBackController {
    @Autowired
    private FeedBackService feedBackService;

    // 业主：发送建议
    @PostMapping("/add")
    public Map<String, Object> addFeedback(@RequestBody FeedBack feedback, HttpSession session) {
        Map<String, Object> result = new HashMap<>();
        try {
            User user = (User) session.getAttribute("currentUser");
            if (user == null) {
                result.put("success", false);
                result.put("message", "用户未登录");
                return result;
            }
            
            feedback.setUser_id(user.getId());
            if (feedBackService.addFeedback(feedback)) {
                result.put("success", true);
                result.put("message", "建议提交成功");
            } else {
                result.put("success", false);
                result.put("message", "提交失败");
            }
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "提交失败：" + e.getMessage());
        }
        return result;
    }

    // 查询用户的反馈记录
    @GetMapping("/my")
    public Map<String, Object> getMyFeedbacks(HttpSession session) {
        Map<String, Object> result = new HashMap<>();
        try {
            User user = (User) session.getAttribute("currentUser");
            if (user == null) {
                result.put("success", false);
                result.put("message", "用户未登录");
                return result;
            }
            
            List<FeedBack> feedbacks = feedBackService.getFeedbacksByUserId(user.getId());
            result.put("success", true);
            result.put("data", feedbacks);
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "查询失败：" + e.getMessage());
        }
        return result;
    }

    // 管理员：获取所有反馈
    @GetMapping("/all")
    public Map<String, Object> getAllFeedbacks() {
        Map<String, Object> result = new HashMap<>();
        try {
            List<FeedBack> feedbacks = feedBackService.getAllFeedbacks();
            result.put("success", true);
            result.put("data", feedbacks);
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "查询失败：" + e.getMessage());
        }
        return result;
    }

    // 管理员：回复反馈
    @PostMapping("/reply")
    public Map<String, Object> replyFeedback(@RequestBody FeedBack feedback, HttpSession session) {
        Map<String, Object> result = new HashMap<>();
        try {
            User admin = (User) session.getAttribute("currentUser");
            if (admin == null || !"admin".equals(admin.getRole())) {
                result.put("success", false);
                result.put("message", "权限不足");
                return result;
            }
            
            feedback.setAdmin_id(admin.getId());
            if (feedback.getStatus() == null) {
                feedback.setStatus("已完成");
            }
            
            if (feedBackService.replyFeedback(feedback)) {
                result.put("success", true);
                result.put("message", "回复成功");
            } else {
                result.put("success", false);
                result.put("message", "回复失败");
            }
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "回复失败：" + e.getMessage());
        }
        return result;
    }

    // 按状态查询反馈
    @GetMapping("/status/{status}")
    public Map<String, Object> getFeedbacksByStatus(@PathVariable String status) {
        Map<String, Object> result = new HashMap<>();
        try {
            List<FeedBack> feedbacks = feedBackService.getFeedbacksByStatus(status);
            result.put("success", true);
            result.put("data", feedbacks);
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "查询失败：" + e.getMessage());
        }
        return result;
    }

    // 管理员：更新反馈状态
    @PostMapping("/updateStatus")
    public Map<String, Object> updateFeedbackStatus(@RequestBody Map<String, Object> params, HttpSession session) {
        Map<String, Object> result = new HashMap<>();
        try {
            User admin = (User) session.getAttribute("currentUser");
            if (admin == null || !"admin".equals(admin.getRole())) {
                result.put("success", false);
                result.put("message", "权限不足");
                return result;
            }
            
            Integer feedbackId = (Integer) params.get("feedback_id");
            String status = (String) params.get("status");
            
            if (feedbackId == null || status == null) {
                result.put("success", false);
                result.put("message", "参数不完整");
                return result;
            }
            
            FeedBack feedback = new FeedBack();
            feedback.setFeedback_id(feedbackId);
            feedback.setStatus(status);
            
            if (feedBackService.updateFeedbackStatus(feedback)) {
                result.put("success", true);
                result.put("message", "状态更新成功");
            } else {
                result.put("success", false);
                result.put("message", "状态更新失败");
            }
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "状态更新失败：" + e.getMessage());
        }
        return result;
    }
}

