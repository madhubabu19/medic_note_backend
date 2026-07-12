package com.mb.controller;

import com.mb.dto.Doctordto;
import jakarta.persistence.EntityNotFoundException;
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

import com.mb.entity.Doctor;
import com.mb.services.DoctorService;
@RestController
@RequestMapping("/api/doctor")

@CrossOrigin("*")
public class DoctorController {
	@Autowired
	private DoctorService doctorService;
	@PostMapping
	public ResponseEntity<?> save(@RequestBody Doctordto doctordto)
	{
		Doctor d= doctorService.postDoctor(doctordto);
		if(d!=null) {
			return ResponseEntity.status(HttpStatus.CREATED).build();
		}else{
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
		}
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<?> update(@PathVariable Long id,  @RequestBody Doctordto doctordto) {
		try {
			Doctor d = doctorService.updatebyId(id, doctordto);
			return  ResponseEntity.ok(d);
		} catch (EntityNotFoundException exception) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(exception.getMessage());
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("something went wrong ");
		}

	}
	
	
	@GetMapping("/all")
	public ResponseEntity<?> getAll()
	{


		return  ResponseEntity.ok(doctorService.getAll());


	}





	
	@GetMapping("/{id}")
	public ResponseEntity<?> getbyid(@PathVariable Long id)
	{

		try {
			return ResponseEntity.ok(doctorService.getbyId(id));
		}
		catch(EntityNotFoundException ex){
			return  ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
		}
		catch(Exception e)
		{
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("something went wrong");

		}

	}
	
	
	@DeleteMapping("/{id}")
	public   ResponseEntity<?> delete(@PathVariable Long id)
	{


		try {
			doctorService.delete(id);
			return ResponseEntity.ok("deleted successfully");
		}
		catch(EntityNotFoundException ex){
			return  ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
		}
		catch(Exception e)
		{
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("something went wrong");

		}


	}
	

}
