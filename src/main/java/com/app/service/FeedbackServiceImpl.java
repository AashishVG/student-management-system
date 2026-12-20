package com.app.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.app.dao.FeedbackDao;
import com.app.pojos.Feedback;
import com.app.pojos.Student;
@Service
public class FeedbackServiceImpl implements FeedbackService {
	
	@Autowired
	FeedbackDao feedbackDao;

	@Override
	public List<Feedback> getAllFeedback() {
		// TODO Auto-generated method stub
		return feedbackDao.findAll();
	}

	@Override
	public Feedback addFeedback(Feedback feedback) {
		// TODO Auto-generated method stub
		return feedbackDao.save(feedback);
	}

	@Override
	public Feedback getFeedbackById(Integer id) {
		return feedbackDao.findById(id).orElseThrow(() -> new RuntimeException("Invalid feedback id : updation failed!!"));
	}

	@Override
	public void deleteFeedback(Integer id) {
		feedbackDao.deleteById(id);

	}

	@Override
	public Feedback updateFeedback(Integer id, Feedback feedback) {
		Feedback existingFeedback = feedbackDao.findById(id).orElseThrow(() -> new RuntimeException("Invalid feedback id : updation failed!!"));
		existingFeedback.setCourse(feedback.getCourse());
		existingFeedback.setFaculty(feedback.getFaculty());
		existingFeedback.setJsonFeedback(feedback.getJsonFeedback());
		existingFeedback.setRating(feedback.getRating());
		existingFeedback.setStudent(feedback.getStudent());
		
		return feedbackDao.save(existingFeedback);
	}


}
