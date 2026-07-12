package com.mb.services;

import java.util.List;
import java.util.Optional;

import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.mb.dto.Doctordto;
import com.mb.entity.Doctor;
import com.mb.repository.DoctorRepository;

import lombok.RequiredArgsConstructor;

@Service

@RequiredArgsConstructor
public class DoctorServiceImpl implements DoctorService {
     @Autowired
	private final DoctorRepository doctorRepository;
	 @Autowired
	private AuthenticationManager authmanager;
	private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(12);

	
	
	
	   public Doctor postDoctor(Doctordto doctordto)
	    {

			return saveOrUpdate(new Doctor(),doctordto);
	    }
	 
	  

	
	public Doctor saveOrUpdate(Doctor doctor,Doctordto doctordto)
	{
		doctor.setId(doctordto.getId());
		doctor.setName(doctordto.getName());
		doctor.setEmail(doctordto.getEmail());
		doctor.setSpecialization(doctordto.getSpecialization());


		doctor.setPassword(encoder.encode(doctordto.getPassword()));
//		return userrepo.save(user);
		
		
		return doctorRepository.save( doctor);
	}
	
	public List<Doctor> getAll()
	{


		return doctorRepository.findAll();
	}
	
	public  Doctor updatebyId(Long id,Doctordto doctordto)
	{

		Optional<Doctor> doctorOptional=  doctorRepository.findById(id);
		if(doctorOptional.isPresent())
		{
			return   saveOrUpdate(doctorOptional.get(),doctordto);
		}
		else {
			throw new EntityNotFoundException(" doctor is not found with id"+ id);
		}
	}
	
	public Doctor  getbyId(Long id) {
		Optional<Doctor> dr=  doctorRepository.findById(id);

		if(dr.isPresent()){
			return dr.get();
		}else {
			throw new EntityNotFoundException("doctor with the id is not found "+id );
		}
	}
	
	public void delete(Long id)
	{
		Optional<Doctor> dr=  doctorRepository.findById(id);

		if(dr.isPresent()){
			 doctorRepository.deleteById(id);
		}else {
			throw new EntityNotFoundException("doctor with the id is not found "+id );
		}
	}

	public String verify(Doctor doctor) {

		Authentication authentication =
				authmanager.authenticate(new UsernamePasswordAuthenticationToken(doctor.getEmail(),doctor.getPassword()));

		if(authentication.isAuthenticated())
			return jwtService.generateToken(doctor.getEmail());

		return "fail";
	}

	@Autowired
	private PasswordEncoder passwordEncoder;

	public void registerUser(String rawPassword) {
		String encodedPassword = passwordEncoder.encode(rawPassword);
		// Save encodedPassword in the database
	}
	

	
	 
}
