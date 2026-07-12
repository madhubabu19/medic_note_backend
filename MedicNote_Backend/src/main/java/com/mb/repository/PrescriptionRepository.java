package com.mb.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mb.entity.Prescription;

public interface PrescriptionRepository extends JpaRepository<Prescription, Long> {

}
