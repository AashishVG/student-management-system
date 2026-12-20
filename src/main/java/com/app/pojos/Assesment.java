package com.app.pojos;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToOne;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import lombok.Data;
import lombok.ToString.Exclude;

@Data
@Entity
public class Assesment {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	Integer id;
	String name;
	@Temporal(TemporalType.DATE)
	Date scheduled;
	Integer duration;
	@Column(name = "marks_obtained")
	Integer marksObtained;
	@Column(name = "total_marks")
	Integer totalMarks;
	
	@Exclude
	@ManyToOne
	Course course;
	
	@Exclude
	@ManyToOne
	Student student;
}
