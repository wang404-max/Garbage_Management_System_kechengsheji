package com.hkd.service.impl;

import com.hkd.dao.FeedBackDao;
import com.hkd.domain.FeedBack;
import com.hkd.service.FeedBackService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class FeedBackServiceImpl implements FeedBackService {
    @Autowired
    private FeedBackDao feedBackDao;

    @Override
    public boolean addFeedback(FeedBack feedback) {
        feedback.setStatus("待处理");
        feedback.setCreate_time(new Date());
        return feedBackDao.insertFeedback(feedback) > 0;
    }

    @Override
    public List<FeedBack> getFeedbacksByUserId(int user_id) {
        return feedBackDao.getFeedbacksByUserId(user_id);
    }

    @Override
    public FeedBack getFeedbackById(int feedback_id) {
        return feedBackDao.getFeedbackById(feedback_id);
    }

    @Override
    public List<FeedBack> getAllFeedbacks() {
        return feedBackDao.getAllFeedbacks();
    }

    @Override
    public boolean replyFeedback(FeedBack feedback) {
        feedback.setReply_time(new Date());
        if (feedback.getStatus() == null || "待处理".equals(feedback.getStatus())) {
            feedback.setStatus("处理中");
        }
        return feedBackDao.updateFeedback(feedback) > 0;
    }

    @Override
    public List<FeedBack> getFeedbacksByStatus(String status) {
        return feedBackDao.getFeedbacksByStatus(status);
    }

    @Override
    public boolean updateFeedbackStatus(FeedBack feedback) {
        return feedBackDao.updateFeedbackStatus(feedback) > 0;
    }
}

