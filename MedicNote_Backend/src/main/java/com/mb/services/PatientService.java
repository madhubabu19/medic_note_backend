package com.mb.services;

import com.mb.dto.PatientDto;
import com.mb.entity.Patient;

import java.util.List;

public interface PatientService {

    public Patient postpatient(PatientDto patientDto);
    public Patient saveOrUpdate(Patient patient,PatientDto patientdto);
    public List<Patient> getAll();
    public  Patient updatebyId(Long id,PatientDto patientDto);
    public Patient  getbyId(Long id);
    public void delete(Long id);

}
