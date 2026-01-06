package com.hkd.domain;

public class WasteInfo {
    private int waste_id;
    private String waste_name;
    private int category_id;
    private String disposal_guide;
    private String image_url;
    private WasteCategory category; // 关联的分类信息

    public int getWaste_id() {
        return waste_id;
    }

    public void setWaste_id(int waste_id) {
        this.waste_id = waste_id;
    }

    public String getWaste_name() {
        return waste_name;
    }

    public void setWaste_name(String waste_name) {
        this.waste_name = waste_name;
    }

    public int getCategory_id() {
        return category_id;
    }

    public void setCategory_id(int category_id) {
        this.category_id = category_id;
    }

    public String getDisposal_guide() {
        return disposal_guide;
    }

    public void setDisposal_guide(String disposal_guide) {
        this.disposal_guide = disposal_guide;
    }

    public String getImage_url() {
        return image_url;
    }

    public void setImage_url(String image_url) {
        this.image_url = image_url;
    }

    public WasteCategory getCategory() {
        return category;
    }

    public void setCategory(WasteCategory category) {
        this.category = category;
    }

    @Override
    public String toString() {
        return "WasteInfo{" +
                "waste_id=" + waste_id +
                ", waste_name='" + waste_name + '\'' +
                ", category_id=" + category_id +
                ", disposal_guide='" + disposal_guide + '\'' +
                ", image_url='" + image_url + '\'' +
                '}';
    }
}

