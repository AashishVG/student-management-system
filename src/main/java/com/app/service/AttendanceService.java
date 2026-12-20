package com.app.service;

import java.util.List;

import com.app.pojos.Attendance;
import com.app.pojos.Student;

public interface AttendanceService {
	 List<Attendance> getAllAttendances();
	 Attendance addAttendance(Attendance attendance);
	   Attendance getAttendanceById(Integer id);
	   void deleteAttendance(Integer id);
	Attendance updateAttendance(Integer id, Attendance attendance);
	List<Attendance> getAttendanceByStudentId(Student student);
}
