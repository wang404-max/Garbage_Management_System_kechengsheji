package com.hkd.service.impl;

import com.hkd.dao.WasteCategoryDao;
import com.hkd.domain.WasteCategory;
import com.hkd.service.WasteCategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class WasteCategoryServiceImpl implements WasteCategoryService {
    @Autowired
    private WasteCategoryDao wasteCategoryDao;

    @Override
    public List<WasteCategory> getAllCategories() {
        return wasteCategoryDao.getAllCategories();
    }

    @Override
    public WasteCategory getCategoryById(int category_id) {
        return wasteCategoryDao.getCategoryById(category_id);
    }

    @Override
    public boolean addCategory(WasteCategory category) {
        category.setCreate_time(new Date());
        return wasteCategoryDao.insertCategory(category) > 0;
    }

    @Override
    public boolean updateCategory(WasteCategory category) {
        return wasteCategoryDao.updateCategory(category) > 0;
    }

    @Override
    public boolean deleteCategory(int category_id) {
        return wasteCategoryDao.deleteCategory(category_id) > 0;
    }
}

