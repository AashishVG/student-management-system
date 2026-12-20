package com.app.pojos;

import javax.persistence.Column;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.MappedSuperclass;

import lombok.Data;

@Data
@MappedSuperclass
public class User {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	Integer id;
	@Column(nullable = false,length = 50)
	String password;
	@Column(nullable = false,length = 50)
	String fname;
	@Column(nullable = false,length = 50)
	String lname;
	@Column(nullable = false,length = 50)
	String username;
	@Column(nullable = false,length = 60)
	String email;
	@Column(nullable = false,length = 15)
	String contact;
	@Column(nullable = false,length = 10)
	String role;
}
