package com.mb.dto;

import java.time.LocalDate;

import com.mb.entity.Doctor;
import com.mb.entity.Patient;

import jakarta.persistence.ManyToOne;
import lombok.Data;
@Data
public class PrescriptionDto {

	
	  private Long id;
	    private Doctor doctor;

	    
	    private Patient patient;

	    private String diagnosis;
	    private String medicines;
	    private String notes;
	    private LocalDate date;
}
