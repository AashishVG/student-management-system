package com.app.dao;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.app.pojos.Submission;

@Transactional
public interface SubmissionDao extends JpaRepository<Submission, Integer>{

}
