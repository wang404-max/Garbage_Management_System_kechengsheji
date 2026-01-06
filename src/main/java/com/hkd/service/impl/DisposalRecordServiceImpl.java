package com.hkd.service.impl;

import com.hkd.dao.DisposalRecordDao;
import com.hkd.dao.WasteInfoDao;
import com.hkd.domain.DisposalRecord;
import com.hkd.domain.WasteInfo;
import com.hkd.service.DisposalRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;
import java.util.Map;

@Service
public class DisposalRecordServiceImpl implements DisposalRecordService {
    @Autowired
    private DisposalRecordDao disposalRecordDao;
    
    @Autowired
    private WasteInfoDao wasteInfoDao;

    @Override
    @Transactional
    public boolean addDisposalRecord(DisposalRecord record) {
        // 根据垃圾名称查找正确的分类（精确匹配优先）
        List<WasteInfo> wasteInfos = wasteInfoDao.searchWasteByName(record.getWaste_name());
        
        int actualCategoryId = 0;
        // 优先查找精确匹配
        WasteInfo exactMatch = wasteInfos.stream()
            .filter(w -> w.getWaste_name().equals(record.getWaste_name()))
            .findFirst()
            .orElse(null);
        
        if (exactMatch != null) {
            actualCategoryId = exactMatch.getCategory_id();
        } else if (!wasteInfos.isEmpty()) {
            // 如果没有精确匹配，使用第一个匹配结果
            actualCategoryId = wasteInfos.get(0).getCategory_id();
        }
        
        record.setActual_classify_id(actualCategoryId);
        
        // 判断分类是否正确
        if (actualCategoryId > 0 && record.getUser_classify_id() == actualCategoryId) {
            record.setIs_correct(1);
            record.setError_msg(null);
        } else {
            record.setIs_correct(0);
            if (actualCategoryId > 0) {
                WasteInfo correctWaste = exactMatch != null ? exactMatch : wasteInfos.get(0);
                String categoryName = correctWaste.getCategory() != null ? 
                    correctWaste.getCategory().getCategory_name() : "未知分类";
                String guide = correctWaste.getDisposal_guide() != null ? 
                    correctWaste.getDisposal_guide() : 
                    (correctWaste.getCategory() != null && correctWaste.getCategory().getDescription() != null ? 
                     correctWaste.getCategory().getDescription() : "暂无指导信息");
                record.setError_msg("分类错误！" + record.getWaste_name() + " 应该属于：" + 
                    categoryName + "。指导信息：" + guide);
            } else {
                record.setError_msg("未找到该垃圾的分类信息，请咨询管理员。");
            }
        }
        
        record.setDisposal_time(new Date());
        record.setProcess_status("待处理");
        
        return disposalRecordDao.insertRecord(record) > 0;
    }

    @Override
    public List<DisposalRecord> getRecordsByUserId(int user_id) {
        return disposalRecordDao.getRecordsByUserId(user_id);
    }

    @Override
    public DisposalRecord getRecordById(int record_id) {
        return disposalRecordDao.getRecordById(record_id);
    }

    @Override
    public List<DisposalRecord> getAllRecords() {
        return disposalRecordDao.getAllRecords();
    }

    @Override
    public boolean updateProcessStatus(int record_id, String process_status) {
        return disposalRecordDao.updateProcessStatus(record_id, process_status, new Date()) > 0;
    }

    @Override
    public List<Map<String, Object>> getDisposalStatisticsByDate() {
        return disposalRecordDao.getDisposalStatisticsByDate();
    }

    @Override
    public List<Map<String, Object>> getDisposalStatisticsByCategory() {
        return disposalRecordDao.getDisposalStatisticsByCategory();
    }

    @Override
    public List<Map<String, Object>> getAccuracyStatistics() {
        return disposalRecordDao.getAccuracyStatistics();
    }

    @Override
    public List<Map<String, Object>> getProcessStatusStatistics() {
        return disposalRecordDao.getProcessStatusStatistics();
    }
}

