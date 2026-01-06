package com.hkd.dao;

import com.hkd.domain.WasteInfo;
import org.apache.ibatis.annotations.*;

import java.util.List;

public interface WasteInfoDao {
    @Select("SELECT w.*, c.category_name, c.description FROM waste_info w " +
            "LEFT JOIN waste_category c ON w.category_id = c.category_id " +
            "ORDER BY w.waste_id")
    @Results({
            @Result(property = "waste_id", column = "waste_id"),
            @Result(property = "waste_name", column = "waste_name"),
            @Result(property = "category_id", column = "category_id"),
            @Result(property = "disposal_guide", column = "disposal_guide"),
            @Result(property = "image_url", column = "image_url"),
            @Result(property = "category.category_id", column = "category_id"),
            @Result(property = "category.category_name", column = "category_name"),
            @Result(property = "category.description", column = "description")
    })
    List<WasteInfo> getAllWasteInfo();

    @Select("SELECT w.*, c.category_name, c.description FROM waste_info w " +
            "LEFT JOIN waste_category c ON w.category_id = c.category_id " +
            "WHERE w.waste_id = #{waste_id}")
    @Results({
            @Result(property = "waste_id", column = "waste_id"),
            @Result(property = "waste_name", column = "waste_name"),
            @Result(property = "category_id", column = "category_id"),
            @Result(property = "disposal_guide", column = "disposal_guide"),
            @Result(property = "image_url", column = "image_url"),
            @Result(property = "category.category_id", column = "category_id"),
            @Result(property = "category.category_name", column = "category_name"),
            @Result(property = "category.description", column = "description")
    })
    WasteInfo getWasteInfoById(int waste_id);

    @Select("SELECT w.*, c.category_name, c.description FROM waste_info w " +
            "LEFT JOIN waste_category c ON w.category_id = c.category_id " +
            "WHERE w.waste_name LIKE CONCAT('%', #{waste_name}, '%')")
    @Results({
            @Result(property = "waste_id", column = "waste_id"),
            @Result(property = "waste_name", column = "waste_name"),
            @Result(property = "category_id", column = "category_id"),
            @Result(property = "disposal_guide", column = "disposal_guide"),
            @Result(property = "image_url", column = "image_url"),
            @Result(property = "category.category_id", column = "category_id"),
            @Result(property = "category.category_name", column = "category_name"),
            @Result(property = "category.description", column = "description")
    })
    List<WasteInfo> searchWasteByName(String waste_name);

    @Select("SELECT w.*, c.category_name, c.description FROM waste_info w " +
            "LEFT JOIN waste_category c ON w.category_id = c.category_id " +
            "WHERE w.category_id = #{category_id}")
    @Results({
            @Result(property = "waste_id", column = "waste_id"),
            @Result(property = "waste_name", column = "waste_name"),
            @Result(property = "category_id", column = "category_id"),
            @Result(property = "disposal_guide", column = "disposal_guide"),
            @Result(property = "image_url", column = "image_url"),
            @Result(property = "category.category_id", column = "category_id"),
            @Result(property = "category.category_name", column = "category_name"),
            @Result(property = "category.description", column = "description")
    })
    List<WasteInfo> getWasteByCategory(int category_id);

    @Insert("INSERT INTO waste_info(waste_name, category_id, disposal_guide, image_url) " +
            "VALUES(#{waste_name}, #{category_id}, #{disposal_guide}, #{image_url})")
    @Options(useGeneratedKeys = true, keyProperty = "waste_id")
    int insertWasteInfo(WasteInfo wasteInfo);

    @Update("UPDATE waste_info SET waste_name = #{waste_name}, category_id = #{category_id}, " +
            "disposal_guide = #{disposal_guide}, image_url = #{image_url} WHERE waste_id = #{waste_id}")
    int updateWasteInfo(WasteInfo wasteInfo);

    @Delete("DELETE FROM waste_info WHERE waste_id = #{waste_id}")
    int deleteWasteInfo(int waste_id);
}

