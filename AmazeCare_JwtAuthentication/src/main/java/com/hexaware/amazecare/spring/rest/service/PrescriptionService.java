package com.hexaware.amazecare.spring.rest.service;

import java.util.List;
import com.hexaware.amazecare.spring.rest.entity.Prescription;
import com.hexaware.amazecare.spring.rest.dto.PrescriptionDTO;

public interface PrescriptionService {
    
    public Prescription addPrescription(PrescriptionDTO prescriptionDto);
    
    public Prescription updatePrescription( PrescriptionDTO prescriptionDto);
    
    public PrescriptionDTO getRecordById(int prescriptionId);
    
    public List<Prescription> getByConsultation(int consultationId);
    
    public List<Prescription> getMedicineByPrescription(int medicineId);
    
    public void deletePrescription(String dosage);
}
