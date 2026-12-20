package com.app.pojos;

import javax.persistence.Column;
import javax.persistence.Embeddable;

import lombok.Data;

@Data
@Embeddable
public class Address {
	@Column(name="building_no",nullable = false,length = 20)
	String buildingNo;
	@Column(nullable = false,length = 100)
	String street;
	@Column(nullable = false,length = 30)
	String city;
	@Column(nullable = false,length = 50)
	String state;
	@Column(nullable = false,length = 10)
	String pincode;
}
