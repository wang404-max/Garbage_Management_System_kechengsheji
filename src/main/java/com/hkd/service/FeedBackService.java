package com.hkd.service;

import com.hkd.domain.FeedBack;

import java.util.List;

public interface FeedBackService {
    boolean addFeedback(FeedBack feedback);
    List<FeedBack> getFeedbacksByUserId(int user_id);
    FeedBack getFeedbackById(int feedback_id);
    List<FeedBack> getAllFeedbacks();
    boolean replyFeedback(FeedBack feedback);
    List<FeedBack> getFeedbacksByStatus(String status);
    boolean updateFeedbackStatus(FeedBack feedback);
}

