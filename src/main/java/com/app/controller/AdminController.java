package com.app.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.app.dto.AdminDTO;
import com.app.pojos.Admin;
import com.app.service.AdminService;

@CrossOrigin
@RestController
@RequestMapping("/admin")
public class AdminController {
	public AdminController() {
		System.out.println(getClass()+" controller");
	}
	
	@Autowired
	AdminService adminService;
	
	@GetMapping
	public List<AdminDTO> getAllAdmins(){
		List<AdminDTO> adminDTOs=new ArrayList<AdminDTO>();
		List<Admin> admins=adminService.getAllAdmins();
		if(admins!=null)
			admins.forEach(a->adminDTOs.add(AdminDTO.adminToDTO(a)));
		System.out.println("getAllAdmins");
		return adminDTOs;
	}
	
	@PostMapping
	public ResponseEntity<Admin> addAdmin(@RequestBody Admin admin) {
		return new ResponseEntity<Admin>(adminService.addAdmin(admin), HttpStatus.CREATED) ;
	}
	
	@GetMapping("{id}")
	public ResponseEntity<AdminDTO> getAdminByID(@PathVariable(value = "id") Integer id){
		System.out.println("getAdminID "+id);
		AdminDTO adminDTO=AdminDTO.adminToDTO(adminService.getAdminByID(id));
		return new ResponseEntity<AdminDTO>(adminDTO,HttpStatus.OK);
	}
	
	@PutMapping("{id}")
	public ResponseEntity<Admin> updateAdmin(@PathVariable(value = "id") Integer id,@RequestBody Admin admin){
		return new ResponseEntity<Admin>(adminService.updateAdmin(id,admin),HttpStatus.OK);
	}
	
	@DeleteMapping("{id}")
	public ResponseEntity<String> deleteAdmin(@PathVariable(value = "id") Integer id){
		adminService.deleteAdmin(id);
		return new ResponseEntity<String>("Admin deleted !!",HttpStatus.OK);
	}
}
