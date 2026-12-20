package com.app.dao;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.app.pojos.Attendance;
import com.app.pojos.Student;

@Transactional
public interface AttendanceDao extends JpaRepository<Attendance, Integer> {
	public 	List<Attendance> findByStudent (Student student);
}
