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

import com.app.dto.FacultyDTO;
import com.app.pojos.Faculty;
import com.app.service.FacultyService;

@CrossOrigin
@RestController
@RequestMapping("/faculty")
public class FacultyController {
	public FacultyController() {
		System.out.println(getClass()+" controller");
	}
	
	@Autowired
	FacultyService facultyService;
	
	@GetMapping
	public ArrayList<FacultyDTO> getAllFaculties(){		
		ArrayList<FacultyDTO> facultyDTOs=new ArrayList<FacultyDTO>();
		List<Faculty> faculties= facultyService.getAllFaculties();
		if(faculties!=null) {	
			faculties.forEach(s->facultyDTOs.add(FacultyDTO.facultyToDTO(s)));	
		}
		System.out.println(facultyDTOs);
		return facultyDTOs;
	}
	
	@PostMapping
	public ResponseEntity<Faculty> addFaculty(@RequestBody Faculty faculty) {
		return new ResponseEntity<Faculty>(facultyService.addFaculty(faculty), HttpStatus.CREATED) ;
	}
	
	@GetMapping("{id}")
	public ResponseEntity<FacultyDTO> getFacultyByID(@PathVariable(value = "id") Integer id){
		FacultyDTO facultyDTO=FacultyDTO.facultyToDTO(facultyService.getFacultyByID(id));
		return new ResponseEntity<FacultyDTO>(facultyDTO,HttpStatus.OK);
	}
	
	@PutMapping("{id}")
	public ResponseEntity<Faculty> updateFaculty(@PathVariable(value = "id") Integer id,@RequestBody Faculty faculty){
		return new ResponseEntity<Faculty>(facultyService.updateFaculty(id,faculty),HttpStatus.OK);
	}
	
	@DeleteMapping("{id}")
	public ResponseEntity<String> deleteFaculty(@PathVariable(value = "id") Integer id){
		facultyService.deleteFaculty(id);
		return new ResponseEntity<String>("Faculty deleted !!",HttpStatus.OK);
	}
}
