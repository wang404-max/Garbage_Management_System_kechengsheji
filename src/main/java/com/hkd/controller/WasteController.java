package com.hkd.controller;

import com.hkd.domain.WasteCategory;
import com.hkd.domain.WasteInfo;
import com.hkd.service.WasteCategoryService;
import com.hkd.service.WasteInfoService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/waste")
public class WasteController {
    @Autowired
    private WasteCategoryService wasteCategoryService;
    
    @Autowired
    private WasteInfoService wasteInfoService;

    // 获取所有分类
    @GetMapping("/categories")
    public Map<String, Object> getAllCategories() {
        Map<String, Object> result = new HashMap<>();
        try {
            List<WasteCategory> categories = wasteCategoryService.getAllCategories();
            result.put("success", true);
            result.put("data", categories);
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "获取分类列表失败：" + e.getMessage());
        }
        return result;
    }

    // 获取所有垃圾信息
    @GetMapping("/info")
    public Map<String, Object> getAllWasteInfo() {
        Map<String, Object> result = new HashMap<>();
        try {
            List<WasteInfo> wasteInfos = wasteInfoService.getAllWasteInfo();
            // 为每个垃圾信息自动填充图片URL（如果为空）
            for (WasteInfo wasteInfo : wasteInfos) {
                if (wasteInfo.getImage_url() == null || wasteInfo.getImage_url().trim().isEmpty()) {
                    if (wasteInfo.getCategory() != null && wasteInfo.getCategory().getCategory_name() != null) {
                        String defaultImageUrl = getDefaultImageByCategory(wasteInfo.getCategory().getCategory_name());
                        wasteInfo.setImage_url(defaultImageUrl);
                    }
                }
            }
            result.put("success", true);
            result.put("data", wasteInfos);
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "获取垃圾信息失败：" + e.getMessage());
        }
        return result;
    }

    // 根据ID获取垃圾详细信息
    @GetMapping("/info/{id}")
    public Map<String, Object> getWasteInfoById(@PathVariable int id) {
        Map<String, Object> result = new HashMap<>();
        try {
            WasteInfo wasteInfo = wasteInfoService.getWasteInfoById(id);
            if (wasteInfo != null) {
                // 自动填充图片URL（如果为空）
                if (wasteInfo.getImage_url() == null || wasteInfo.getImage_url().trim().isEmpty()) {
                    if (wasteInfo.getCategory() != null && wasteInfo.getCategory().getCategory_name() != null) {
                        String defaultImageUrl = getDefaultImageByCategory(wasteInfo.getCategory().getCategory_name());
                        wasteInfo.setImage_url(defaultImageUrl);
                    }
                }
                result.put("success", true);
                result.put("data", wasteInfo);
            } else {
                result.put("success", false);
                result.put("message", "未找到该垃圾信息");
            }
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "获取垃圾信息失败：" + e.getMessage());
        }
        return result;
    }

    // 搜索垃圾
    @GetMapping("/search")
    public Map<String, Object> searchWaste(@RequestParam String name) {
        Map<String, Object> result = new HashMap<>();
        try {
            List<WasteInfo> wasteInfos = wasteInfoService.searchWasteByName(name);
            // 为每个垃圾信息自动填充图片URL（如果为空）
            for (WasteInfo wasteInfo : wasteInfos) {
                if (wasteInfo.getImage_url() == null || wasteInfo.getImage_url().trim().isEmpty()) {
                    if (wasteInfo.getCategory() != null && wasteInfo.getCategory().getCategory_name() != null) {
                        String defaultImageUrl = getDefaultImageByCategory(wasteInfo.getCategory().getCategory_name());
                        wasteInfo.setImage_url(defaultImageUrl);
                    }
                }
            }
            result.put("success", true);
            result.put("data", wasteInfos);
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "搜索失败：" + e.getMessage());
        }
        return result;
    }

    // 管理员：添加分类
    @PostMapping("/category/add")
    public Map<String, Object> addCategory(@RequestBody WasteCategory category, HttpSession session) {
        Map<String, Object> result = new HashMap<>();
        try {
            if (wasteCategoryService.addCategory(category)) {
                result.put("success", true);
                result.put("message", "添加成功");
            } else {
                result.put("success", false);
                result.put("message", "添加失败");
            }
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "添加失败：" + e.getMessage());
        }
        return result;
    }

    // 管理员：更新分类
    @PostMapping("/category/update")
    public Map<String, Object> updateCategory(@RequestBody WasteCategory category) {
        Map<String, Object> result = new HashMap<>();
        try {
            if (wasteCategoryService.updateCategory(category)) {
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

    // 管理员：删除分类
    @DeleteMapping("/category/{id}")
    public Map<String, Object> deleteCategory(@PathVariable int id) {
        Map<String, Object> result = new HashMap<>();
        try {
            if (wasteCategoryService.deleteCategory(id)) {
                result.put("success", true);
                result.put("message", "删除成功");
            } else {
                result.put("success", false);
                result.put("message", "删除失败");
            }
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "删除失败：" + e.getMessage());
        }
        return result;
    }

    // 管理员：添加垃圾信息
    @PostMapping("/info/add")
    public Map<String, Object> addWasteInfo(@RequestBody WasteInfo wasteInfo) {
        Map<String, Object> result = new HashMap<>();
        try {
            // 如果没有提供图片URL，根据分类自动匹配默认图片
            if (wasteInfo.getImage_url() == null || wasteInfo.getImage_url().trim().isEmpty()) {
                WasteCategory category = wasteCategoryService.getCategoryById(wasteInfo.getCategory_id());
                if (category != null) {
                    String defaultImageUrl = getDefaultImageByCategory(category.getCategory_name());
                    wasteInfo.setImage_url(defaultImageUrl);
                }
            }
            
            if (wasteInfoService.addWasteInfo(wasteInfo)) {
                result.put("success", true);
                result.put("message", "添加成功");
            } else {
                result.put("success", false);
                result.put("message", "添加失败");
            }
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "添加失败：" + e.getMessage());
        }
        return result;
    }
    
    /**
     * 根据分类名称获取默认图片URL
     */
    private String getDefaultImageByCategory(String categoryName) {
        if (categoryName == null) {
            return null;
        }
        
        // 根据分类名称匹配默认图片
        switch (categoryName) {
            case "可回收物":
                return "/images/waste/废纸.jpg"; // 废纸图片
            case "有害垃圾":
                return "/images/waste/电池.jpg"; // 电池图片
            case "厨余垃圾":
                return "/images/waste/香蕉皮.jpg"; // 香蕉皮图片
            case "其他垃圾":
                return "/images/waste/玻璃.jpg"; // 玻璃图片
            default:
                return null;
        }
    }

    // 管理员：更新垃圾信息
    @PostMapping("/info/update")
    public Map<String, Object> updateWasteInfo(@RequestBody WasteInfo wasteInfo) {
        Map<String, Object> result = new HashMap<>();
        try {
            // 如果没有提供图片URL，根据分类自动匹配默认图片
            if (wasteInfo.getImage_url() == null || wasteInfo.getImage_url().trim().isEmpty()) {
                WasteCategory category = wasteCategoryService.getCategoryById(wasteInfo.getCategory_id());
                if (category != null) {
                    String defaultImageUrl = getDefaultImageByCategory(category.getCategory_name());
                    wasteInfo.setImage_url(defaultImageUrl);
                }
            }
            
            if (wasteInfoService.updateWasteInfo(wasteInfo)) {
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

    // 管理员：删除垃圾信息
    @DeleteMapping("/info/{id}")
    public Map<String, Object> deleteWasteInfo(@PathVariable int id) {
        Map<String, Object> result = new HashMap<>();
        try {
            if (wasteInfoService.deleteWasteInfo(id)) {
                result.put("success", true);
                result.put("message", "删除成功");
            } else {
                result.put("success", false);
                result.put("message", "删除失败");
            }
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "删除失败：" + e.getMessage());
        }
        return result;
    }
}

