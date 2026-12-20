package com.app.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.app.pojos.Submission;
import com.app.service.SubmissionService;
@CrossOrigin
@RestController
@RequestMapping("/submission")
public class SubmissionController {

	@Autowired
	SubmissionService submissionService;
	
	@GetMapping
	 List<Submission> getAllSubmissions() {
		return submissionService.getAllSubmissions();
	}
	
	@PostMapping
	public ResponseEntity<Submission> addSubmission(@RequestBody Submission submission) {
		return new ResponseEntity<Submission>(submissionService.addSubmission(submission), HttpStatus.CREATED);
		 
	 }
	
	@GetMapping("{id}")
	public ResponseEntity<Submission> getSubmissionById(@PathVariable(value = "id") Integer id){
		return new ResponseEntity<Submission>(submissionService.getSubmissionById(id), HttpStatus.OK);
		 
	}
	
	@PutMapping("{id}")
	public ResponseEntity<Submission> updateSubmission(@PathVariable Integer id,@RequestBody Submission submission){
		return new ResponseEntity<Submission>(submissionService.updateSubmission(id,submission), HttpStatus.OK);

	}

	@DeleteMapping("{id}")
	public ResponseEntity<String> deleteSubmission(@PathVariable(value = "id") Integer id){
		submissionService.deleteSubmission(id);
		return new ResponseEntity<String>("submission deleted", HttpStatus.OK);
	}
}
