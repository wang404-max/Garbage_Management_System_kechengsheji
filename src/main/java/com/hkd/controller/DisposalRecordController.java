package com.hkd.controller;

import com.hkd.domain.DisposalRecord;
import com.hkd.domain.User;
import com.hkd.service.DisposalRecordService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/disposal")
public class DisposalRecordController {
    @Autowired
    private DisposalRecordService disposalRecordService;

    // 投放垃圾（发布垃圾）
    @PostMapping("/add")
    public Map<String, Object> addDisposalRecord(@RequestBody DisposalRecord record, HttpSession session) {
        Map<String, Object> result = new HashMap<>();
        try {
            User user = (User) session.getAttribute("currentUser");
            if (user == null) {
                result.put("success", false);
                result.put("message", "用户未登录");
                return result;
            }
            
            record.setUser_id(user.getId());
            if (disposalRecordService.addDisposalRecord(record)) {
                result.put("success", true);
                result.put("message", "投放成功");
                // 返回记录信息，包含错误提示
                DisposalRecord savedRecord = disposalRecordService.getRecordById(record.getRecord_id());
                result.put("data", savedRecord);
                if (savedRecord.getIs_correct() == 0) {
                    result.put("hasError", true);
                    result.put("errorMsg", savedRecord.getError_msg());
                }
            } else {
                result.put("success", false);
                result.put("message", "投放失败");
            }
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "投放失败：" + e.getMessage());
        }
        return result;
    }

    // 查询用户的投放记录
    @GetMapping("/records")
    public Map<String, Object> getMyRecords(HttpSession session) {
        Map<String, Object> result = new HashMap<>();
        try {
            User user = (User) session.getAttribute("currentUser");
            if (user == null) {
                result.put("success", false);
                result.put("message", "用户未登录");
                return result;
            }
            
            List<DisposalRecord> records = disposalRecordService.getRecordsByUserId(user.getId());
            result.put("success", true);
            result.put("data", records);
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "查询失败：" + e.getMessage());
        }
        return result;
    }

    // 管理员：获取所有投放记录
    @GetMapping("/records/all")
    public Map<String, Object> getAllRecords() {
        Map<String, Object> result = new HashMap<>();
        try {
            List<DisposalRecord> records = disposalRecordService.getAllRecords();
            result.put("success", true);
            result.put("data", records);
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "查询失败：" + e.getMessage());
        }
        return result;
    }

    // 管理员：更新处理状态
    @PostMapping("/updateStatus")
    public Map<String, Object> updateProcessStatus(@RequestBody Map<String, Object> params) {
        Map<String, Object> result = new HashMap<>();
        try {
            int recordId = (Integer) params.get("record_id");
            String status = (String) params.get("process_status");
            
            if (disposalRecordService.updateProcessStatus(recordId, status)) {
                result.put("success", true);
                result.put("message", "更新成功");
            } else {
                result.put("success", false);
                result.put("message", "更新失败");
            }
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "更新失败：" + e.getMessage());
        }
        return result;
    }
}

