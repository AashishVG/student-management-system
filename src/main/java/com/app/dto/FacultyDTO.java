package com.app.dto;

import com.app.pojos.Address;
import com.app.pojos.Course;
import com.app.pojos.Faculty;

public class FacultyDTO {
	Integer id;
	String fname;
	String lname;
	String username;
	String email;
	String contact;
	String role;
	Address address;
	Course course;
	Integer courseid;
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getFname() {
		return fname;
	}
	public void setFname(String fname) {
		this.fname = fname;
	}
	public String getLname() {
		return lname;
	}
	public void setLname(String lname) {
		this.lname = lname;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getContact() {
		return contact;
	}
	public void setContact(String contact) {
		this.contact = contact;
	}
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	public Address getAddress() {
		return address;
	}
	public void setAddress(Address address) {
		this.address = address;
	}
	public String getCourse() {
		return course.getName();
	}
	public Integer getCourseid() {
		return course.getId();
	}
	public void setCourse(Course course) {
		this.course = course;
	}
	
	public void setCourseid(Integer courseid) {
		this.courseid = courseid;
	}
	public static FacultyDTO facultyToDTO(Faculty faculty) {
		FacultyDTO facultyDTO=new FacultyDTO();
		facultyDTO.address=faculty.getAddress();
		facultyDTO.contact=faculty.getContact();
		facultyDTO.course=faculty.getCourse();
		System.out.println(faculty.getCourse());
			facultyDTO.courseid=faculty.getCourse().getId();
		facultyDTO.email=faculty.getEmail();
		facultyDTO.fname=faculty.getFname();
		facultyDTO.lname=faculty.getLname();
		facultyDTO.id=faculty.getId();
		facultyDTO.role=faculty.getRole();
		facultyDTO.username=faculty.getUsername();
		return facultyDTO;
	}
}
