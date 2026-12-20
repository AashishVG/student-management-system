package com.app.pojos;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToOne;

import lombok.Data;
import lombok.ToString.Exclude;

@Data
@Entity
public class Submission {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	Integer id;
	@Column(nullable = false,length = 50)
	String assignment;
	@Column(nullable = false)
	String assignmentUpload;
	Boolean statusUpload;
	
	@Exclude
	@ManyToOne
	Student student;
	@Exclude
	@ManyToOne
	Course course;
}
