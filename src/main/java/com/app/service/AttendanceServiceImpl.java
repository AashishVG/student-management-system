package com.app.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.app.dao.AttendanceDao;
import com.app.pojos.Attendance;
import com.app.pojos.Student;

@Service
public class AttendanceServiceImpl implements AttendanceService {

	@Autowired
	AttendanceDao attendanceDao;
	
	@Override
	public List<Attendance> getAllAttendances() {
		// TODO Auto-generated method stub
		return attendanceDao.findAll();
	}

	@Override
	public Attendance addAttendance(Attendance attendance) {
		// TODO Auto-generated method stub
		return attendanceDao.save(attendance);
	}

	@Override
	public Attendance getAttendanceById(Integer id) {
		// TODO Auto-generated method stub
		return attendanceDao.findById(id).orElseThrow(() -> new RuntimeException("Invalid Attendance id : updation failed!"));
	}

	@Override
	public Attendance updateAttendance(Integer id,Attendance attendance) {
		Attendance existingattendance=attendanceDao.findById(id).orElseThrow(() -> new RuntimeException("Invalid Attendance id : updation failed!"));
		
//		existingattendance.setId(attendance.getId());
		existingattendance.setDate(attendance.getDate());
		existingattendance.setDuration(attendance.getDuration());
		existingattendance.setStatus(attendance.getStatus());
		existingattendance.setStudent(attendance.getStudent());
		
		
		return attendanceDao.save(existingattendance);
	}
	

	@Override
	public void deleteAttendance(Integer id) {
		// TODO Auto-generated method stub
		attendanceDao.deleteById(id);
	}

	@Override
	public List<Attendance> getAttendanceByStudentId(Student student) {
		List<Attendance> attendances = attendanceDao.findByStudent(student);
		return attendances;
	}

}
