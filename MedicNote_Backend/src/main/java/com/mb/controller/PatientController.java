package com.mb.controller;

import com.mb.dto.PatientDto;
import com.mb.entity.Doctor;
import com.mb.entity.Patient;
import com.mb.entity.Prescription;
import com.mb.services.PatientService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/patient")

@CrossOrigin("*")
public class PatientController {
@Autowired
    public PatientService patientService;

    @PostMapping
    ResponseEntity<?> post(@RequestBody PatientDto patientDto)
    {
        Patient patient      = patientService.postpatient(patientDto);
        if(patient !=null){

            return ResponseEntity.status(HttpStatus.CREATED).build();
        }else {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }

    }
      @PutMapping("/{id}")
    ResponseEntity<?> update(@PathVariable Long id,@RequestBody PatientDto patientdto)
    {
        try {
            Patient d = patientService.updatebyId(id,patientdto);
            return  ResponseEntity.ok(d);
        } catch (EntityNotFoundException exception) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(exception.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("something went wrong ");
        }

    }

    @GetMapping("/all")
    ResponseEntity<?> getAll()
    {
        return  ResponseEntity.ok(patientService.getAll());
    }
    @GetMapping("/{id}")
    ResponseEntity<?> getbyId(@PathVariable Long id)
    {

        try {
            return ResponseEntity.ok(patientService.getbyId(id));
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
    ResponseEntity<?> delete(@PathVariable Long id)
    {
        try {
            patientService.delete(id);
            return ResponseEntity.ok("deleted Successfully");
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
