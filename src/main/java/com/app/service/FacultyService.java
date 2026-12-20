package com.app.service;

import java.util.List;

import com.app.pojos.Faculty;

public interface FacultyService {
	List<Faculty> getAllFaculties();
	Faculty addFaculty(Faculty faculty);
	Faculty getFacultyByID(Integer id);
	Faculty updateFaculty(Integer id,Faculty faculty);
	void deleteFaculty(Integer id);
	Faculty authenticate(String email,String password);
}
