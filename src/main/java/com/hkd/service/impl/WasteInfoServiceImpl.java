package com.hkd.service.impl;

import com.hkd.dao.WasteInfoDao;
import com.hkd.domain.WasteInfo;
import com.hkd.service.WasteInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WasteInfoServiceImpl implements WasteInfoService {
    @Autowired
    private WasteInfoDao wasteInfoDao;

    @Override
    public List<WasteInfo> getAllWasteInfo() {
        return wasteInfoDao.getAllWasteInfo();
    }

    @Override
    public WasteInfo getWasteInfoById(int waste_id) {
        return wasteInfoDao.getWasteInfoById(waste_id);
    }

    @Override
    public List<WasteInfo> searchWasteByName(String waste_name) {
        return wasteInfoDao.searchWasteByName(waste_name);
    }

    @Override
    public List<WasteInfo> getWasteByCategory(int category_id) {
        return wasteInfoDao.getWasteByCategory(category_id);
    }

    @Override
    public boolean addWasteInfo(WasteInfo wasteInfo) {
        return wasteInfoDao.insertWasteInfo(wasteInfo) > 0;
    }

    @Override
    public boolean updateWasteInfo(WasteInfo wasteInfo) {
        return wasteInfoDao.updateWasteInfo(wasteInfo) > 0;
    }

    @Override
    public boolean deleteWasteInfo(int waste_id) {
        return wasteInfoDao.deleteWasteInfo(waste_id) > 0;
    }
}

