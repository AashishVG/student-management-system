package com.app.service;

import java.util.List;

import com.app.pojos.Admin;

public interface AdminService {
	List<Admin> getAllAdmins();
	Admin addAdmin(Admin admin);
	Admin getAdminByID(Integer id);
	Admin updateAdmin(Integer id,Admin admin);
	void deleteAdmin(Integer id);
	Admin authenticate(String email,String password);
}
