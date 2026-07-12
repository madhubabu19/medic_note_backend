package com.mb.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mb.entity.Doctor;

public interface DoctorRepository extends JpaRepository<Doctor, Long>{
    Doctor findByemail(String email);

    Doctor findByEmail(String email);
}
