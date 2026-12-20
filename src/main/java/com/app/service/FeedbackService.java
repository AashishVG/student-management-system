package com.app.service;

import java.util.List;

import com.app.pojos.Feedback;
import com.app.pojos.Student;

public interface FeedbackService {
	
	 List<Feedback> getAllFeedback();
	 Feedback addFeedback(Feedback feedback);
	 Feedback getFeedbackById(Integer id);
	 void deleteFeedback(Integer id);
	 Feedback updateFeedback(Integer id, Feedback feedback);
}
