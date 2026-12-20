package com.app.dao;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.app.pojos.Student;

@Transactional
public interface StudentDao extends JpaRepository<Student, Integer>{
	List<Student> findByEmailAndPassword(String email,String password);
}
