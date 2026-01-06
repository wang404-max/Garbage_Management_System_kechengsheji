package com.hkd.service;

import com.hkd.domain.DisposalRecord;

import java.util.List;
import java.util.Map;

public interface DisposalRecordService {
    boolean addDisposalRecord(DisposalRecord record);
    List<DisposalRecord> getRecordsByUserId(int user_id);
    DisposalRecord getRecordById(int record_id);
    List<DisposalRecord> getAllRecords();
    boolean updateProcessStatus(int record_id, String process_status);
    List<Map<String, Object>> getDisposalStatisticsByDate();
    List<Map<String, Object>> getDisposalStatisticsByCategory();
    List<Map<String, Object>> getAccuracyStatistics();
    List<Map<String, Object>> getProcessStatusStatistics();
}

