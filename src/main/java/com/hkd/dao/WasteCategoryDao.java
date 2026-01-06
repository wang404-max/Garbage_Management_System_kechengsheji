package com.hkd.dao;

import com.hkd.domain.WasteCategory;
import org.apache.ibatis.annotations.*;

import java.util.List;

public interface WasteCategoryDao {
    @Select("SELECT * FROM waste_category ORDER BY category_id")
    List<WasteCategory> getAllCategories();

    @Select("SELECT * FROM waste_category WHERE category_id = #{category_id}")
    WasteCategory getCategoryById(int category_id);

    @Insert("INSERT INTO waste_category(category_name, description, create_time) VALUES(#{category_name}, #{description}, #{create_time})")
    @Options(useGeneratedKeys = true, keyProperty = "category_id")
    int insertCategory(WasteCategory category);

    @Update("UPDATE waste_category SET category_name = #{category_name}, description = #{description} WHERE category_id = #{category_id}")
    int updateCategory(WasteCategory category);

    @Delete("DELETE FROM waste_category WHERE category_id = #{category_id}")
    int deleteCategory(int category_id);
}

