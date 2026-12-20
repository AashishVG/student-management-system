package com.app.pojos;

import javax.persistence.Entity;

import lombok.Data;


@Data
@Entity
public class Admin extends User{
//	@Id
//	@GeneratedValue(strategy = GenerationType.IDENTITY)
//	Integer aid;
//	@Column(nullable = false,length = 50)
//	String aname;
//	String contactno;
//	@Column(nullable = false,length = 60)
//	String email;
//	@Column(nullable = false,length = 50)
//	String password;
}
