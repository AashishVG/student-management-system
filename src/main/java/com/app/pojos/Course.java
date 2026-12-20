package com.app.pojos;

import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;

import com.fasterxml.jackson.annotation.JsonIgnore;

import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString.Exclude;

@Getter
@Setter
@NoArgsConstructor
@Entity
public class Course {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	Integer id;
	@Column(nullable = false,length = 50)
	String name;
	@Column(nullable = false,length = 50)
	String description;
	Integer duration;
	Double fees;
	
	@JsonIgnore
	@Exclude
	@OneToMany(mappedBy = "course",cascade = CascadeType.ALL, orphanRemoval = true)
	List<Student> students;
	
	@JsonIgnore
	@Exclude
	@OneToOne(mappedBy = "course",cascade = CascadeType.ALL, orphanRemoval = true)
	Faculty faculty;
	
	@JsonIgnore
	@Exclude
	@OneToMany (mappedBy = "course",cascade = CascadeType.ALL, orphanRemoval = true)
	List<Submission> submissions;
	
	@JsonIgnore
	@Exclude
	@OneToMany (mappedBy = "course",cascade = CascadeType.ALL, orphanRemoval = true)
	List<Assesment> assesment;
	
	@JsonIgnore
	@Exclude
	@OneToMany (mappedBy = "course",cascade = CascadeType.ALL, orphanRemoval = true)
	List<Feedback> feedback;

	@Override
	public String toString() {
		return "Course [id=" + id + ", name=" + name + ", description=" + description + ", duration=" + duration
				+ ", fees=" + fees + "]";
	}	
	
}
