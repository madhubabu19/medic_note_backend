package com.mb.services;

import com.mb.entity.Doctor;
import com.mb.repository.DoctorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomUserDetailsService {

    @Autowired
    private DoctorRepository doctorRepo;


    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Doctor doctor = doctorRepo.findByEmail(email);
        if (doctor == null) throw new UsernameNotFoundException("Doctor not found with email: " + email);

        return new org.springframework.security.core.userdetails.User(
                doctor.getEmail(),
                doctor.getPassword(),
                List.of(new SimpleGrantedAuthority("SPECIALIZATION_" + doctor.getSpecialization().toUpperCase()))
        );
    }

}
