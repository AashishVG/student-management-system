package com.app.controller;

import java.util.ArrayList;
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

import com.app.dto.StudentDTO;
import com.app.pojos.Student;
import com.app.service.FeedbackService;
import com.app.service.StudentService;
import com.app.service.SubmissionService;

@CrossOrigin
@RestController
@RequestMapping("/student")
public class StudentController {
	public StudentController() {
		System.out.println("Student controller");
	}
	
	@Autowired
	StudentService studentService;
	
	@Autowired
	FeedbackService feedbackService;
	
	@Autowired
	SubmissionService submissionService;
	
	@GetMapping
	public ArrayList<StudentDTO> getAllStudents(){
		ArrayList<StudentDTO> studentDTOs=new ArrayList<StudentDTO>();
		System.out.println("getAllStudents");
		List<Student> students= studentService.getStudents();
		if(students!=null) {		
		students.forEach(s->studentDTOs.add(StudentDTO.studentToDTO(s)));
		}
		return studentDTOs;
	}
	
	@PostMapping
	public ResponseEntity<Student> addStudent(@RequestBody Student student) {
		
		
		return new ResponseEntity<Student>(studentService.addStudent(student), HttpStatus.CREATED) ;
	}
	
	@GetMapping("{id}")
	public ResponseEntity<StudentDTO> getStudentByID(@PathVariable(value = "id") Integer id){
		StudentDTO studentDTO=StudentDTO.studentToDTO(studentService.getStudentByID(id));
		return new ResponseEntity<StudentDTO>(studentDTO,HttpStatus.OK);
	}
	
	@PutMapping("{id}")
	public ResponseEntity<Student> updateStudent(@PathVariable(value = "id") Integer id,@RequestBody Student student){
		return new ResponseEntity<Student>(studentService.updateStudent(id,student),HttpStatus.OK);
	}
	
	@DeleteMapping("{id}")
	public ResponseEntity<String> deleteStudent(@PathVariable(value = "id") Integer id){
		studentService.deleteStudent(id);
		
		return new ResponseEntity<String>("Student deleted !!",HttpStatus.OK);
	}
}
