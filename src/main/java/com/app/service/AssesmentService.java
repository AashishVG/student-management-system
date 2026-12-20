package com.app.service;

import java.util.List;

import com.app.pojos.Assesment;
import com.app.pojos.Course;

public interface AssesmentService {
	 List<Assesment> getAllAssesments();
	 Assesment addAssesment(Assesment assesment);
	   Assesment getAssesmentById(Integer id);
	   void deleteAssesment(Integer id);
	Assesment updateAssesment(Integer id, Assesment assesment);
}
