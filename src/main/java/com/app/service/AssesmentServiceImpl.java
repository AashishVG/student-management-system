package com.app.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.app.dao.AssesmentDao;
import com.app.pojos.Assesment;
@Service
public class AssesmentServiceImpl implements AssesmentService {

	@Autowired
	AssesmentDao assesmentDao;
	
	@Override
	public List<Assesment> getAllAssesments() {
		// TODO Auto-generated method stub
		return assesmentDao.findAll();
	}

	@Override
	public Assesment addAssesment(Assesment assesment) {
		// TODO Auto-generated method stub
		return assesmentDao.save(assesment);
	}

	@Override
	public Assesment getAssesmentById(Integer id) {
		// TODO Auto-generated method stub
		return assesmentDao.findById(id).orElseThrow(() -> new RuntimeException("Invalid Assessment id : updation failed!"));
	}

	@Override
	public Assesment updateAssesment(Integer id,Assesment assesment) {
		Assesment existingassesment=assesmentDao.findById(id).orElseThrow(() -> new RuntimeException("Invalid Assessment id : updation failed!"));
		
//		existingassesment.setId(assesment.getId());
		existingassesment.setCourse(assesment.getCourse());
		existingassesment.setDuration(assesment.getDuration());
		existingassesment.setMarksObtained(assesment.getMarksObtained());
		existingassesment.setName(assesment.getName());
	
		existingassesment.setScheduled(assesment.getScheduled());
		existingassesment.setTotalMarks(assesment.getTotalMarks());
		
		
		return assesmentDao.save(existingassesment);
	}
	

	@Override
	public void deleteAssesment(Integer id) {
		// TODO Auto-generated method stub
		assesmentDao.deleteById(id);
	}

}
