package com.mb.services;

import com.mb.dto.PrescriptionDto;
import com.mb.entity.Prescription;

import java.util.List;

public interface PrescriptionService {
    public Prescription post(PrescriptionDto prescriptionDto);
    public List<Prescription> getAll();
    public  Prescription getbyid(Long id);
    public void   delete(Long id);
    public Prescription updateById(Long id,PrescriptionDto prescriptionDto);

}
