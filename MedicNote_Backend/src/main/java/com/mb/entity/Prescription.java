package com.mb.entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Entity
@Data
public class Prescription {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	 private Long id;


    @ManyToOne
    private Doctor doctor;

    @ManyToOne
    private Patient patient;

    private String diagnosis;
    private String medicines;
    private String notes;
    private LocalDate date;
	
	
	

}
