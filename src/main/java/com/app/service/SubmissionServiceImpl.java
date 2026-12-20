package com.app.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.app.dao.SubmissionDao;
import com.app.pojos.Submission;
@Service
public class SubmissionServiceImpl implements SubmissionService {

	@Autowired
	SubmissionDao submissiondao;
	
	@Override
	public List<Submission> getAllSubmissions() {
		// TODO Auto-generated method stub
		return submissiondao.findAll();
	}

	@Override
	public Submission addSubmission(Submission submission) {
		// TODO Auto-generated method stub
		return submissiondao.save(submission);
	}

	@Override
	public Submission getSubmissionById(Integer id) {
		// TODO Auto-generated method stub
		 return submissiondao.findById(id).orElseThrow(() -> new RuntimeException("Invalid submission id : updation failed!!"));
	}

	@Override
	public void deleteSubmission(Integer id) {
		submissiondao.deleteById(id);
		
	}

	@Override
	public Submission updateSubmission(Integer id, Submission submission) {
		Submission existingsubmission = submissiondao.findById(id).orElseThrow(() -> new RuntimeException("Invalid submission id : updation failed!!"));
		existingsubmission.setAssignment(submission.getAssignment());
		existingsubmission.setAssignmentUpload(submission.getAssignmentUpload());
		existingsubmission.setCourse(submission.getCourse());
		existingsubmission.setStatusUpload(submission.getStatusUpload());
		existingsubmission.setStudent(submission.getStudent());
		
		return submissiondao.save(existingsubmission);
	}
	
}
