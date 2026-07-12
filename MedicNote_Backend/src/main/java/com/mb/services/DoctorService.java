package com.mb.services;

import java.util.List;

import com.mb.dto.Doctordto;
import com.mb.entity.Doctor;

public interface DoctorService {

	public Doctor postDoctor(Doctordto doctordto);

	public Doctor saveOrUpdate(Doctor doctor,Doctordto doctordto);
	
	public List<Doctor> getAll();
	
	public  Doctor updatebyId(Long id,Doctordto doctordto);
	
	public Doctor  getbyId(Long id);
	
	public void delete(Long id);

}
