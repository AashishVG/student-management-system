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

import com.app.pojos.Course;
import com.app.service.CourseService;
@CrossOrigin
@RestController
@RequestMapping("/course")
public class CourseController {

	@Autowired
	CourseService courseservice;
	
	@GetMapping
	public List<Course> getAllCourses(){
		return courseservice.getAllCourses();
	}
	@PostMapping
	public ResponseEntity<Course> addCourse(@RequestBody Course course){
		return new ResponseEntity<Course>(courseservice.addCourse(course),HttpStatus.CREATED);
	}

   @GetMapping("{id}")
   public ResponseEntity<Course> getCourseById(@PathVariable(value="id") Integer id){
	   return new ResponseEntity<Course>(courseservice.getCourseById(id),HttpStatus.OK); 
   }
	
   @PutMapping("{id}")
   public ResponseEntity<Course> updateCourse(@PathVariable(value="id") Integer id,@RequestBody Course course){
	   return new ResponseEntity<Course>(courseservice.updateCourse(id,course),HttpStatus.OK);
   }
   
   @DeleteMapping("{id}")
   public ResponseEntity<String> deleteCourse(@PathVariable(value="id") Integer id){
	   courseservice.deleteCourse(id);
	   return new ResponseEntity<String>("Course deleted",HttpStatus.OK);	   
   }
	
}
