package com.app.dao;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.app.pojos.Assesment;

@Transactional
public interface AssesmentDao extends JpaRepository<Assesment, Integer> {

}
