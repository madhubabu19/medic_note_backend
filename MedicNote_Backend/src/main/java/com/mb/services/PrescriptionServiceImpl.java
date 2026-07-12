package com.mb.services;

import com.mb.dto.PrescriptionDto;
import com.mb.entity.Prescription;
import com.mb.repository.PrescriptionRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PrescriptionServiceImpl implements PrescriptionService {

    private final PrescriptionRepository prescriptionRepository;


    public Prescription post(PrescriptionDto prescriptionDto)
    {
        return  saveorUpdate(new Prescription(),prescriptionDto);
    }

    public Prescription saveorUpdate(Prescription prescription, PrescriptionDto prescriptiondto)
    {
        prescription.setId(prescriptiondto.getId());
        prescription.setDate(prescriptiondto.getDate());
        prescription.setDiagnosis(prescriptiondto.getDiagnosis());
        prescription.setDoctor(prescriptiondto.getDoctor());
        prescription.setNotes(prescriptiondto.getNotes());
        prescription.setMedicines(prescription.getMedicines());
        prescription.setDate(prescriptiondto.getDate());
       return  prescriptionRepository.save(prescription);
    }

    public List<Prescription> getAll()
    {

        return prescriptionRepository.findAll();
    }

    public  Prescription getbyid(Long id)
    {
        Optional<Prescription> pr=prescriptionRepository.findById(id);
       if(pr.isPresent())
       {
           return pr.get();
       }
       else {
           throw new EntityNotFoundException(" there is no prescription with the given id"+id);
       }
    }

    public void   delete(Long id)
    {
        Optional<Prescription> pr=prescriptionRepository.findById(id);
        if(pr.isPresent())
        {
             prescriptionRepository.deleteById(id);
        }
        else {
            throw new EntityNotFoundException(" there is no prescription with the given id"+id);
        }

    }

    public Prescription updateById(Long id,PrescriptionDto prescriptionDto)
    {
        Optional<Prescription> pr=prescriptionRepository.findById(id);
        if(pr.isPresent())
        {
            return saveorUpdate(pr.get(),prescriptionDto);
        }else {
            throw new EntityNotFoundException("prescription with this id is not found"+id);
        }

    }



}
