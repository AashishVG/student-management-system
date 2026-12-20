package com.app.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.app.dao.CourseDao;
import com.app.pojos.Course;
@Service
public class CourseServiceImpl implements CourseService {

	@Autowired
	CourseDao coursedao;
	
	@Override
	public List<Course> getAllCourses() {
		// TODO Auto-generated method stub
		return coursedao.findAll();
	}

	@Override
	public Course addCourse(Course course) {
		// TODO Auto-generated method stub
		return coursedao.save(course);
	}

	@Override
	public Course getCourseById(Integer id) {
		// TODO Auto-generated method stub
		return coursedao.findById(id).orElseThrow(() -> new RuntimeException("Invalid course id : updation failed!"));
	}

	@Override
	public Course updateCourse(Integer id,Course course) {
		Course existingcourse=coursedao.findById(id).orElseThrow(() -> new RuntimeException("Invalid Course id : upation failed!"));
	
		existingcourse.setName(course.getName());
		existingcourse.setDescription(course.getDescription());
		existingcourse.setDuration(course.getDuration());
		existingcourse.setFees(course.getFees());
//		existingcourse.setAssesment(course.getAssesment());
//		existingcourse.setStudents(course.getStudents());
		existingcourse.setFaculty(course.getFaculty());
//        existingcourse.setSubmissions(course.getSubmissions());		
		
     return coursedao.save(existingcourse);
       
		
	}

	
	@Override
	public void deleteCourse(Integer id) {
		coursedao.deleteById(id);
	}
	
	
	
}
