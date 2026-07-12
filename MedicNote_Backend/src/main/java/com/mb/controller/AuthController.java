package com.mb.controller;

import com.mb.dto.AuthRequestDto;
import com.mb.dto.AuthResponseDto;
import com.mb.entity.Doctor;
import com.mb.repository.DoctorRepository;
import com.mb.services.CustomUserDetailsService;
import com.mb.util.JWTUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    @Autowired
    private DoctorRepository doctorRepo;
       @Autowired
    private AuthenticationManager authManager;
    @Autowired
    private JWTUtil jwtUtil;
    @Autowired
    private CustomUserDetailsService userDetailsService;
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthRequestDto request){

        authManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
        );

        Doctor doctor = doctorRepo.findByEmail(request.getEmail());
        String token = jwtUtil.generateToken(doctor.getEmail(), doctor.getSpecialization());

        return ResponseEntity.ok(new AuthResponseDto(token));

    }

}
