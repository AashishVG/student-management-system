package com.app.dao;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.app.pojos.Faculty;

@Transactional
public interface FacultyDao extends JpaRepository<Faculty, Integer>{
	List<Faculty> findByEmailAndPassword(String email,String password);
}
