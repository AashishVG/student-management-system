package com.app.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.app.dto.AdminDTO;
import com.app.dto.FacultyDTO;
import com.app.dto.StudentDTO;
import com.app.pojos.Admin;
import com.app.pojos.Faculty;
import com.app.pojos.Login;
import com.app.pojos.Student;
import com.app.service.AdminService;
import com.app.service.FacultyService;
import com.app.service.StudentService;


@CrossOrigin
@RestController
@RequestMapping("/login")
public class LoginController {
	
	@Autowired
	StudentService studentService;
	@Autowired
	AdminService adminService;
	@Autowired
	FacultyService facultyService;
	
	@PostMapping("student")
	public StudentDTO login(@RequestBody Login login){
		System.out.println(login.getEmail()+" "+login.getPassword());
		Student student= studentService.authenticate(login.getEmail(), login.getPassword());
		StudentDTO studentDTO=StudentDTO.studentToDTO(student);
		return studentDTO;
	}
	
	@PostMapping("admin")
	public AdminDTO loginAdmin(@RequestBody Login login) {
		System.out.println(login.getEmail()+" "+login.getPassword());
		Admin admin=adminService.authenticate(login.getEmail(), login.getPassword());
		AdminDTO adminDTO=AdminDTO.adminToDTO(admin);
		return adminDTO;
	}
	
	@PostMapping("faculty")
	public FacultyDTO loginFaculty(@RequestBody Login login) {
		System.out.println(login.getEmail()+" "+login.getPassword());
		Faculty faculty=facultyService.authenticate(login.getEmail(), login.getPassword());
		FacultyDTO facultyDTO=FacultyDTO.facultyToDTO(faculty);
		return facultyDTO;
	}
}
