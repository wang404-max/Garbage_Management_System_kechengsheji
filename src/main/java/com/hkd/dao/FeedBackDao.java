package com.hkd.dao;

import com.hkd.domain.FeedBack;
import org.apache.ibatis.annotations.*;

import java.util.List;

public interface FeedBackDao {
    @Insert("INSERT INTO feedback(user_id, title, content, status, create_time) " +
            "VALUES(#{user_id}, #{title}, #{content}, #{status}, #{create_time})")
    @Options(useGeneratedKeys = true, keyProperty = "feedback_id")
    int insertFeedback(FeedBack feedback);

    @Select("SELECT * FROM feedback WHERE user_id = #{user_id} ORDER BY create_time DESC")
    List<FeedBack> getFeedbacksByUserId(int user_id);

    @Select("SELECT * FROM feedback WHERE feedback_id = #{feedback_id}")
    FeedBack getFeedbackById(int feedback_id);

    @Select("SELECT f.*, u.username FROM feedback f " +
            "LEFT JOIN user u ON f.user_id = u.id " +
            "ORDER BY f.create_time DESC")
    @Results({
        @Result(property = "feedback_id", column = "feedback_id"),
        @Result(property = "user_id", column = "user_id"),
        @Result(property = "username", column = "username"),
        @Result(property = "title", column = "title"),
        @Result(property = "content", column = "content"),
        @Result(property = "reply_content", column = "reply_content"),
        @Result(property = "status", column = "status"),
        @Result(property = "create_time", column = "create_time"),
        @Result(property = "reply_time", column = "reply_time"),
        @Result(property = "admin_id", column = "admin_id")
    })
    List<FeedBack> getAllFeedbacks();

    @Update("UPDATE feedback SET reply_content = #{reply_content}, status = #{status}, " +
            "reply_time = #{reply_time}, admin_id = #{admin_id} WHERE feedback_id = #{feedback_id}")
    int updateFeedback(FeedBack feedback);

    @Update("UPDATE feedback SET status = #{status} WHERE feedback_id = #{feedback_id}")
    int updateFeedbackStatus(FeedBack feedback);

    @Select("SELECT f.*, u.username FROM feedback f " +
            "LEFT JOIN user u ON f.user_id = u.id " +
            "WHERE f.status = #{status} ORDER BY f.create_time DESC")
    @Results({
        @Result(property = "feedback_id", column = "feedback_id"),
        @Result(property = "user_id", column = "user_id"),
        @Result(property = "username", column = "username"),
        @Result(property = "title", column = "title"),
        @Result(property = "content", column = "content"),
        @Result(property = "reply_content", column = "reply_content"),
        @Result(property = "status", column = "status"),
        @Result(property = "create_time", column = "create_time"),
        @Result(property = "reply_time", column = "reply_time"),
        @Result(property = "admin_id", column = "admin_id")
    })
    List<FeedBack> getFeedbacksByStatus(String status);
}

