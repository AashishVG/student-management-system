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

import com.app.pojos.Assesment;
import com.app.service.AssesmentService;
@CrossOrigin
@RestController
@RequestMapping("/assesment")
public class AssessmentController {

	@Autowired
	AssesmentService assesmentservice;
	@GetMapping
	public List<Assesment> getAllAssessments(){
		return assesmentservice.getAllAssesments();
	}
	@PostMapping
	public ResponseEntity<Assesment> addAssessment(@RequestBody Assesment assesment){
		return new ResponseEntity<Assesment>(assesmentservice.addAssesment(assesment),HttpStatus.CREATED);
	}

   @GetMapping("{id}")
   public ResponseEntity<Assesment> getAssesmentById(@PathVariable(value="id") Integer id){
	   return new ResponseEntity<Assesment>(assesmentservice.getAssesmentById(id), HttpStatus.OK); 
   }
	
   @PutMapping("{id}")
   public ResponseEntity<Assesment> updateAssessment(@PathVariable(value="id") Integer id,@RequestBody Assesment assesment){
	   return new ResponseEntity<Assesment>(assesmentservice.updateAssesment(id, assesment),HttpStatus.OK);
   }
   
   @DeleteMapping("{id}")
   public ResponseEntity<String> deleteAssessment(@PathVariable(value="id") Integer id){
	   assesmentservice.deleteAssesment(id);
	   return new ResponseEntity<String>("assessment deleted",HttpStatus.OK);
   }
	
	
	
}
