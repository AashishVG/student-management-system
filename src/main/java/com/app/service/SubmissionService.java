package com.app.service;

import java.util.List;


import com.app.pojos.Submission;

public interface SubmissionService {
	 List<Submission> getAllSubmissions();
	 Submission addSubmission(Submission submission);
	 Submission getSubmissionById(Integer id);
	//   Assesment updateAssessment(Integer id,Assesment assesment);
	   void deleteSubmission(Integer id);
	   Submission updateSubmission(Integer id, Submission submission);
}
