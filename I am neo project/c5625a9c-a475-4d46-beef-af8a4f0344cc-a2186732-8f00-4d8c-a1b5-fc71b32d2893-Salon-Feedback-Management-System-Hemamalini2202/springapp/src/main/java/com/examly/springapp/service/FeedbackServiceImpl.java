package com.examly.springapp.service;

import com.examly.springapp.model.Feedback;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class FeedbackServiceImpl implements FeedbackService {

    private List<Feedback> feedbackList = new ArrayList<>();
    private long feedbackIdCounter = 1;

    public Feedback addFeedback(Feedback feedback) {
        feedback.setFeedbackId(feedbackIdCounter++);
        feedbackList.add(feedback);
        return feedback;
    }

    public List<Feedback> getAllFeedbacks() {
        return feedbackList;
    }

    public Feedback getFeedbackById(long feedbackId) {
        for (Feedback feedback : feedbackList) {
            if (feedback.getFeedbackId() == feedbackId) {
                return feedback;
            }
        }
        return null;
    }
}
