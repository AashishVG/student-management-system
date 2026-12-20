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

import com.app.pojos.Attendance;
import com.app.pojos.Student;
import com.app.service.AttendanceService;
import com.app.service.StudentService;
@CrossOrigin
@RestController
@RequestMapping("/attendance")
public class AttendanceController {

	@Autowired
	AttendanceService attendanceservice;
	@Autowired
	StudentService studentService;
	
	@GetMapping
	public List<Attendance> getAllAssessments(){
		return attendanceservice.getAllAttendances();
	}
	@PostMapping
	public ResponseEntity<Attendance> addAssessment(@RequestBody Attendance attendance){
		return new ResponseEntity<Attendance>(attendanceservice.addAttendance(attendance),HttpStatus.CREATED);
	}

   @GetMapping("{id}")
   public ResponseEntity<Attendance> getAttendanceById(@PathVariable(value="id") Integer id){
	   return new ResponseEntity<Attendance>(attendanceservice.getAttendanceById(id), HttpStatus.OK); 
   }
	
   @PutMapping("{id}")
   public ResponseEntity<Attendance> updateAssessment(@PathVariable(value="id") Integer id,@RequestBody Attendance attendance){
	   return new ResponseEntity<Attendance>(attendanceservice.updateAttendance(id, attendance),HttpStatus.OK);
   }
   
   @DeleteMapping("{id}")
   public ResponseEntity<String> deleteAssessment(@PathVariable(value="id") Integer id){
	   attendanceservice.deleteAttendance(id);
	   return new ResponseEntity<String>("assessment deleted",HttpStatus.OK);
   }
   
   @GetMapping("student/{id}")
   public List<Attendance> getAttendanceByStudent(@PathVariable(value = "id") Integer id){	   
	   Student student=studentService.getStudentByID(id);
	   List<Attendance> attendance=attendanceservice.getAttendanceByStudentId(student);
	   return attendance;
   }
	
}
