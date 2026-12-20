package com.app.service;

import java.util.List;

import com.app.pojos.Course;

public interface CourseService {
   List<Course> getAllCourses();
   Course addCourse(Course course);
   Course getCourseById(Integer id);
   Course updateCourse(Integer id,Course course);
   void deleteCourse(Integer id);
}
