package com.app.pojos;

import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Embedded;
import javax.persistence.Entity;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;

import com.fasterxml.jackson.annotation.JsonIgnore;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString.Exclude;

@Getter
@Setter
@NoArgsConstructor
@Entity
public class Faculty extends User{
	
	
	
	
	@Embedded
	public Address address;
	
	@Exclude
	@OneToOne
	Course course;
	
	@JsonIgnore
	@Exclude
	@OneToMany (mappedBy = "course",cascade = CascadeType.ALL, orphanRemoval = true)
	List<Feedback> feedback;
	

	@Override
	public String toString() {
		return "Faculty [address=" + address + "]";
	}
	
	
}
