package com.app.pojos;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;

import lombok.Data;
import lombok.ToString.Exclude;
@Data
@Entity
public class Feedback {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	Integer id;
	
//	@JsonProperty(access = Access.WRITE_ONLY)
	@Exclude
	@OneToOne
	@JoinColumn(name = "student_id")
	Student student;
	
	
	@Exclude
	@OneToOne
	@JoinColumn(name = "faculty_id")
	Faculty faculty;
	
	@Exclude
	@ManyToOne
	Course course;
	
	@Column(columnDefinition="VARCHAR(1000)",name = "json_feedback") 
	String jsonFeedback;
	
	Float rating;
}
