package com.hkd.domain;

import java.util.Date;

public class DisposalRecord {
    private int record_id;
    private int user_id;
    private String waste_name;
    private int user_classify_id;
    private int actual_classify_id;
    private int is_correct;
    private String error_msg;
    private String process_status;
    private Date disposal_time;
    private Date feedback_time;

    public int getRecord_id() {
        return record_id;
    }

    public void setRecord_id(int record_id) {
        this.record_id = record_id;
    }

    public int getUser_id() {
        return user_id;
    }

    public void setUser_id(int user_id) {
        this.user_id = user_id;
    }

    public String getWaste_name() {
        return waste_name;
    }

    public void setWaste_name(String waste_name) {
        this.waste_name = waste_name;
    }

    public int getUser_classify_id() {
        return user_classify_id;
    }

    public void setUser_classify_id(int user_classify_id) {
        this.user_classify_id = user_classify_id;
    }

    public int getActual_classify_id() {
        return actual_classify_id;
    }

    public void setActual_classify_id(int actual_classify_id) {
        this.actual_classify_id = actual_classify_id;
    }

    public int getIs_correct() {
        return is_correct;
    }

    public void setIs_correct(int is_correct) {
        this.is_correct = is_correct;
    }

    public String getError_msg() {
        return error_msg;
    }

    public void setError_msg(String error_msg) {
        this.error_msg = error_msg;
    }

    public String getProcess_status() {
        return process_status;
    }

    public void setProcess_status(String process_status) {
        this.process_status = process_status;
    }

    public Date getDisposal_time() {
        return disposal_time;
    }

    public void setDisposal_time(Date disposal_time) {
        this.disposal_time = disposal_time;
    }

    public Date getFeedback_time() {
        return feedback_time;
    }

    public void setFeedback_time(Date feedback_time) {
        this.feedback_time = feedback_time;
    }

    @Override
    public String toString() {
        return "DisposalRecord{" +
                "record_id=" + record_id +
                ", user_id=" + user_id +
                ", waste_name='" + waste_name + '\'' +
                ", user_classify_id=" + user_classify_id +
                ", actual_classify_id=" + actual_classify_id +
                ", is_correct=" + is_correct +
                ", error_msg='" + error_msg + '\'' +
                ", process_status='" + process_status + '\'' +
                ", disposal_time=" + disposal_time +
                ", feedback_time=" + feedback_time +
                '}';
    }
}
