package com.app.dto;

import com.app.pojos.Admin;

public class AdminDTO {
	Integer id;
	String fname;
	String lname;
	String username;
	String email;
	String contact;
	String role;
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
	
	public static AdminDTO adminToDTO(Admin admin) {
		AdminDTO adminDTO=new AdminDTO();
		adminDTO.contact=admin.getContact();
		adminDTO.email=admin.getEmail();
		adminDTO.fname=admin.getFname();
		adminDTO.lname=admin.getLname();
		adminDTO.id=admin.getId();
		adminDTO.role=admin.getRole();
		adminDTO.username=admin.getUsername();
		return adminDTO;
	}
}
