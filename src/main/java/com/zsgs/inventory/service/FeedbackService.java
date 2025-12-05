package com.zsgs.inventory.service;

import com.zsgs.inventory.model.Feedback;
import java.util.ArrayList;
import java.util.List;

public class FeedbackService {
    private static FeedbackService instance;
    private List<Feedback> feedbacks;

    private FeedbackService() {
        this.feedbacks = new ArrayList<>();
    }

    public static synchronized FeedbackService getInstance() {
        if (instance == null) {
            instance = new FeedbackService();
        }
        return instance;
    }

    public void addFeedback(String username, String message) {
        feedbacks.add(new Feedback(username, message));
    }

    public List<Feedback> getAllFeedback() {
        return feedbacks;
    }
}
