package com.app.dto;

import com.app.pojos.Address;
import com.app.pojos.Course;
import com.app.pojos.Student;


public class StudentDTO {
	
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
	
	public static StudentDTO studentToDTO(Student student) {
		StudentDTO studentDTO=new StudentDTO();
		studentDTO.address=student.getAddress();
		studentDTO.contact=student.getContact();
		studentDTO.course=student.getCourse();
		studentDTO.courseid=student.getCourse().getId();
		studentDTO.email=student.getEmail();
		studentDTO.fname=student.getFname();
		studentDTO.lname=student.getLname();
		studentDTO.id=student.getId();
		studentDTO.role=student.getRole();
		studentDTO.username=student.getUsername();
		return studentDTO;
	}
}
