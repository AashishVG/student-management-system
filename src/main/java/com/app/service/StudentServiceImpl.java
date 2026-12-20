package com.app.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.app.dao.StudentDao;
import com.app.dto.StudentDTO;
import com.app.pojos.Student;


@Service
public class StudentServiceImpl implements StudentService{
	@Autowired
	StudentDao studentDao;
	
	public List<Student> getStudents(){
		return studentDao.findAll();
	}
	
	public Student addStudent(Student student) {
		return studentDao.save(student);
	}
	
	public Student getStudentByID(Integer id) {
		return studentDao.findById(id).orElseThrow(() -> new RuntimeException("Invalid user id : updation failed!!!"));
//		Student student= studentDao.findById(id).orElseThrow(() -> new RuntimeException("Invalid user id : updation failed!!!"));
//		StudentDTO studentDTO=StudentDTO.studentToDTO(student);
//		return studentDTO;
	}
	public Student updateStudent(Integer id,Student student) {
		Student existingStudent=studentDao.findById(id).orElseThrow(() -> new RuntimeException("Invalid user id : updation failed!!!"));
		existingStudent.setAddress(student.getAddress());
		existingStudent.setContact(student.getContact());
		existingStudent.setCourse(student.getCourse());
		existingStudent.setEmail(student.getEmail());
		existingStudent.setFname(student.getFname());
		existingStudent.setLname(student.getLname());
		existingStudent.setPassword(student.getPassword());
		existingStudent.setRole(student.getRole());
		existingStudent.setUsername(student.getUsername());
		return studentDao.save(existingStudent);
	}
	public void deleteStudent(Integer id) {
		System.out.println("Delete: "+id);
		studentDao.deleteById(id);		
	}

	@Override
	public Student authenticate(String email, String password) {
		 Student student= studentDao.findByEmailAndPassword(email,password).get(0);
		 
		return student;
	}
	
	/////////////////////////////////////////////////////////////////////
	
	
}
