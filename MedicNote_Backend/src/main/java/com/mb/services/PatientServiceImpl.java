package com.mb.services;


import com.mb.dto.PatientDto;

import com.mb.entity.Doctor;
import com.mb.entity.Patient;
import com.mb.repository.PatientRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PatientServiceImpl implements PatientService {
       @Autowired
    private final PatientRepository patientRepository;
     @Autowired
    private AuthenticationManager authmanager;

    private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(12);






    public Patient postpatient(PatientDto patientDto)
    {

        return saveOrUpdate(new Patient(),patientDto);
    }




    public Patient saveOrUpdate(Patient patient,PatientDto patientdto)
    {
         patient.setId(patientdto.getId());
         patient.setEmail(patientdto.getEmail());
         patient.setDob(patientdto.getDob());
         patient.setName(patientdto.getName());

         return  patientRepository.save(patient);





    }

    public List<Patient> getAll()
    {

        return patientRepository.findAll();
    }

    public  Patient updatebyId(Long id,PatientDto patientDto)
    {
        Optional<Patient> pr= patientRepository.findById(id);
        if(pr.isPresent())
        {
            return  saveOrUpdate(pr.get(),patientDto);
        }
        else {
            throw new EntityNotFoundException("patient with that is is not found "+id);
        }
    }

    public Patient  getbyId(Long id) {

        Optional<Patient> pr= patientRepository.findById(id);
        if(pr.isPresent()){
            return pr.get();
        }
        else{
            throw new EntityNotFoundException(" patient was not found eith that exception"+id);
        }



    }

    public void delete(Long id)
    {
        Optional<Patient> pr=patientRepository.findById(id);
        if(pr.isPresent())
        {
            patientRepository.deleteById(id);
        }
        else {
            throw new EntityNotFoundException(" patient with the given id is not found ");
        }

    }

    @Autowired
    private PasswordEncoder passwordEncoder;

    public void registerUser(String rawPassword) {
        String encodedPassword = passwordEncoder.encode(rawPassword);
        // Save encodedPassword in the database
    }


//    public String verify(Patient patient) {
//
//        Authentication authentication =
//                authmanager.authenticate(new UsernamePasswordAuthenticationToken(patient.getEmail(),patient.getPassword()));
//
//        if(authentication.isAuthenticated())
//            return jwtService.generateToken(patient.getEmail());
//
//        return "fail";
//    }




}
