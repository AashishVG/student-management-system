package com.app.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.app.dao.AdminDao;
import com.app.pojos.Admin;


@Service
public class AdminServiceImpl implements AdminService {
	@Autowired
	AdminDao adminDao;

	@Override
	public List<Admin> getAllAdmins() {
		return adminDao.findAll();
	}

	@Override
	public Admin addAdmin(Admin admin) {
		return adminDao.save(admin);
	}

	@Override
	public Admin getAdminByID(Integer id) {
		return adminDao.findById(id).orElseThrow(() -> new RuntimeException("Invalid user id : updation failed!!!"));
	}

	@Override
	public Admin updateAdmin(Integer id,Admin admin) {
		Admin existingAdmin=adminDao.findById(id).orElseThrow(() -> new RuntimeException("Invalid user id : updation failed!!!"));
		existingAdmin.setContact(admin.getContact());
		existingAdmin.setEmail(admin.getEmail());
		existingAdmin.setFname(admin.getFname());
		existingAdmin.setLname(admin.getLname());
		existingAdmin.setPassword(admin.getPassword());
		existingAdmin.setRole(admin.getRole());
		existingAdmin.setUsername(admin.getUsername());
		
		return adminDao.save(existingAdmin);
	}

	@Override
	public void deleteAdmin(Integer id) {
		adminDao.deleteById(id);
	}

	@Override
	public Admin authenticate(String email, String password) {
		Admin admin= adminDao.findByEmailAndPassword(email, password).get(0);
		return admin;
	}

}
