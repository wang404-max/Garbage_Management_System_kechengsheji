package com.hkd.controller;

import com.hkd.service.DisposalRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/statistics")
public class StatisticsController {
    @Autowired
    private DisposalRecordService disposalRecordService;

    // 按日期统计
    @GetMapping("/byDate")
    public Map<String, Object> getStatisticsByDate() {
        Map<String, Object> result = new HashMap<>();
        try {
            List<Map<String, Object>> statistics = disposalRecordService.getDisposalStatisticsByDate();
            result.put("success", true);
            result.put("data", statistics);
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "获取统计数据失败：" + e.getMessage());
        }
        return result;
    }

    // 按分类统计
    @GetMapping("/byCategory")
    public Map<String, Object> getStatisticsByCategory() {
        Map<String, Object> result = new HashMap<>();
        try {
            List<Map<String, Object>> statistics = disposalRecordService.getDisposalStatisticsByCategory();
            result.put("success", true);
            result.put("data", statistics);
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "获取统计数据失败：" + e.getMessage());
        }
        return result;
    }

    // 准确率统计
    @GetMapping("/accuracy")
    public Map<String, Object> getAccuracyStatistics() {
        Map<String, Object> result = new HashMap<>();
        try {
            List<Map<String, Object>> statistics = disposalRecordService.getAccuracyStatistics();
            result.put("success", true);
            result.put("data", statistics);
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "获取统计数据失败：" + e.getMessage());
        }
        return result;
    }

    // 处理状态统计
    @GetMapping("/processStatus")
    public Map<String, Object> getProcessStatusStatistics() {
        Map<String, Object> result = new HashMap<>();
        try {
            List<Map<String, Object>> statistics = disposalRecordService.getProcessStatusStatistics();
            result.put("success", true);
            result.put("data", statistics);
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "获取统计数据失败：" + e.getMessage());
        }
        return result;
    }
}

