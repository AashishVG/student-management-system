package com.app.dao;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.app.pojos.Admin;

@Transactional
public interface AdminDao extends JpaRepository<Admin, Integer>{
	List<Admin> findByEmailAndPassword(String email,String password);
}
