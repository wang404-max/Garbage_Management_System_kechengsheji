package com.hkd.service;

import com.hkd.domain.WasteCategory;

import java.util.List;

public interface WasteCategoryService {
    List<WasteCategory> getAllCategories();
    WasteCategory getCategoryById(int category_id);
    boolean addCategory(WasteCategory category);
    boolean updateCategory(WasteCategory category);
    boolean deleteCategory(int category_id);
}

