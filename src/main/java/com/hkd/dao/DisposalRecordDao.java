package com.hkd.dao;

import com.hkd.domain.DisposalRecord;
import org.apache.ibatis.annotations.*;

import java.util.Date;
import java.util.List;
import java.util.Map;

public interface DisposalRecordDao {
    @Insert("INSERT INTO disposal_record(user_id, waste_name, user_classify_id, actual_classify_id, " +
            "is_correct, error_msg, process_status, disposal_time) " +
            "VALUES(#{user_id}, #{waste_name}, #{user_classify_id}, #{actual_classify_id}, " +
            "#{is_correct}, #{error_msg}, #{process_status}, #{disposal_time})")
    @Options(useGeneratedKeys = true, keyProperty = "record_id")
    int insertRecord(DisposalRecord record);

    @Select("SELECT * FROM disposal_record WHERE user_id = #{user_id} ORDER BY disposal_time DESC")
    List<DisposalRecord> getRecordsByUserId(int user_id);

    @Select("SELECT * FROM disposal_record WHERE record_id = #{record_id}")
    DisposalRecord getRecordById(int record_id);

    @Select("SELECT * FROM disposal_record ORDER BY disposal_time DESC")
    List<DisposalRecord> getAllRecords();

    @Update("UPDATE disposal_record SET process_status = #{process_status}, feedback_time = #{feedback_time} " +
            "WHERE record_id = #{record_id}")
    int updateProcessStatus(@Param("record_id") int record_id, 
                           @Param("process_status") String process_status,
                           @Param("feedback_time") Date feedback_time);

    @Select("SELECT COUNT(*) as count, DATE_FORMAT(disposal_time, '%Y-%m-%d') as date " +
            "FROM disposal_record GROUP BY DATE_FORMAT(disposal_time, '%Y-%m-%d') " +
            "ORDER BY date DESC LIMIT 30")
    List<Map<String, Object>> getDisposalStatisticsByDate();

    @Select("SELECT COUNT(*) as count, c.category_name " +
            "FROM disposal_record r " +
            "LEFT JOIN waste_category c ON r.actual_classify_id = c.category_id " +
            "GROUP BY c.category_name")
    List<Map<String, Object>> getDisposalStatisticsByCategory();

    @Select("SELECT COUNT(*) as count, is_correct " +
            "FROM disposal_record GROUP BY is_correct")
    List<Map<String, Object>> getAccuracyStatistics();

    @Select("SELECT COUNT(*) as count, process_status " +
            "FROM disposal_record GROUP BY process_status")
    List<Map<String, Object>> getProcessStatusStatistics();
}

