package com.app.pojos;

import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Embedded;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;

import com.fasterxml.jackson.annotation.JsonIgnore;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString.Exclude;

@Getter
@Setter
@NoArgsConstructor
@Entity
public class Student extends User{	
//	@OneToOne
//	Attendance attendance;
//	@OneToOne
//	Performance performance;
//	@Exclude
//	@OneToMany(mappedBy = "student",cascade = CascadeType.ALL, orphanRemoval = true)
//	List<Submission> submissions;
	
	
	@Exclude
	@ManyToOne
	@JoinColumn(name = "course_id")
	Course course;	
	
	
	@Embedded
	Address address;
	
	
	@JsonIgnore
	@Exclude
	@OneToMany (mappedBy = "student",cascade = CascadeType.ALL, orphanRemoval = true)
	List<Feedback> feedback;
	
	@JsonIgnore
	@Exclude
	@OneToMany (mappedBy = "student",cascade = CascadeType.ALL, orphanRemoval = true)
	List<Submission> submissions;
	
	@JsonIgnore
	@Exclude
	@OneToMany (mappedBy = "student",cascade = CascadeType.ALL, orphanRemoval = true)
	List<Assesment> assesment;
	
	@JsonIgnore
	@Exclude
	@OneToMany (mappedBy = "student",cascade = CascadeType.ALL, orphanRemoval = true)
	List<Attendance> attendance;
	
	@Override
	public String toString() {
		return "Student [address=" + address + "]";
	}
	
	
	
	
}
