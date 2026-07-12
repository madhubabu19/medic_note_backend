package com.mb.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mb.entity.Patient;

public interface PatientRepository extends JpaRepository<Patient, Long>{
    Patient findByEmail(String email);

}
