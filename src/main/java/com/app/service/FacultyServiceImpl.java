package com.app.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.app.dao.FacultyDao;
import com.app.pojos.Admin;
import com.app.pojos.Faculty;

@Service
public class FacultyServiceImpl implements FacultyService {

	@Autowired
	FacultyDao facultyDao;
	
	@Override
	public List<Faculty> getAllFaculties() {
		return facultyDao.findAll();
	}

	@Override
	public Faculty addFaculty(Faculty faculty) {
		return facultyDao.save(faculty);
	}

	@Override
	public Faculty getFacultyByID(Integer id) {
		return facultyDao.findById(id).orElseThrow(() -> new RuntimeException("Invalid user id : updation failed!!!"));
	}

	@Override
	public Faculty updateFaculty(Integer id,Faculty faculty) {
		Faculty existingFaculty=facultyDao.findById(id).orElseThrow(() -> new RuntimeException("Invalid user id : updation failed!!!"));
		existingFaculty.setContact(faculty.getContact());
		existingFaculty.setEmail(faculty.getEmail());
		existingFaculty.setFname(faculty.getFname());
		existingFaculty.setLname(faculty.getLname());
		existingFaculty.setPassword(faculty.getPassword());
		existingFaculty.setRole(faculty.getRole());
		existingFaculty.setUsername(faculty.getUsername());
		existingFaculty.setAddress(faculty.getAddress());
		existingFaculty.setCourse(faculty.getCourse());
		return facultyDao.save(existingFaculty);
	}

	@Override
	public void deleteFaculty(Integer id) {
		facultyDao.deleteById(id);
	}

	@Override
	public Faculty authenticate(String email, String password) {
		Faculty faculty= facultyDao.findByEmailAndPassword(email, password).get(0);
		return faculty;
	}

}
