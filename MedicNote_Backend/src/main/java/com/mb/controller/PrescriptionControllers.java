package com.mb.controller;

import com.mb.dto.PrescriptionDto;
import com.mb.entity.Prescription;
import com.mb.services.PrescriptionService;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api/prescriptions")


@CrossOrigin("*")
public class PrescriptionControllers {
     @Autowired
    public PrescriptionService prescriptionService;
    @PostMapping
    public ResponseEntity<?> post(@RequestBody PrescriptionDto prescriptionDto)
    {        Prescription prescription      = prescriptionService.post(prescriptionDto);
        if(prescription !=null){
            return ResponseEntity.status(HttpStatus.CREATED).build();
        }else {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }

    }

    @GetMapping("/all")
    public ResponseEntity<?>   getAll()
    {
        return ResponseEntity.ok(prescriptionService.getAll());
    }


    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id)
    {

        try {
            return ResponseEntity.ok(prescriptionService.getbyid(id));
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
    public ResponseEntity<?> deletebyid(@PathVariable Long id)
    {

        try {
            prescriptionService.delete(id);
            return ResponseEntity.ok("deleted successfully");

        }
        catch(EntityNotFoundException ex){
            return  ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
        }
        catch(Exception e)
        {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("something went wrong");

        }

    }

    @PutMapping("/{id}")
    public  ResponseEntity<?> updateById(@PathVariable Long id,@RequestBody PrescriptionDto prescriptionDto)
    {

        try {
            return ResponseEntity.ok(prescriptionService.updateById(id,prescriptionDto));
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
