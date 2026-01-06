package com.hkd.service;

import com.hkd.domain.WasteInfo;

import java.util.List;

public interface WasteInfoService {
    List<WasteInfo> getAllWasteInfo();
    WasteInfo getWasteInfoById(int waste_id);
    List<WasteInfo> searchWasteByName(String waste_name);
    List<WasteInfo> getWasteByCategory(int category_id);
    boolean addWasteInfo(WasteInfo wasteInfo);
    boolean updateWasteInfo(WasteInfo wasteInfo);
    boolean deleteWasteInfo(int waste_id);
}

