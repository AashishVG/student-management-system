package com.app.service;

import java.util.List;
import java.util.Optional;

import com.app.dto.StudentDTO;
import com.app.pojos.Student;

public interface StudentService {
	List<Student> getStudents();
	Student addStudent(Student student);
	Student getStudentByID(Integer id);
	Student updateStudent(Integer id,Student student);
	void deleteStudent(Integer id);
	Student authenticate(String email,String password);
}
