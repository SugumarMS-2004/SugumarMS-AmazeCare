package com.hexaware.amazecare.spring.rest.restcontroller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.hexaware.amazecare.spring.rest.dto.PrescriptionDTO;
import com.hexaware.amazecare.spring.rest.entity.Prescription;
import com.hexaware.amazecare.spring.rest.service.PrescriptionService;

import jakarta.validation.Valid;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/prescriptions")
public class PrescriptionRestController {

    @Autowired
    private PrescriptionService prescriptionService;

    @PostMapping("/add")
    @PreAuthorize("hasAuthority('DOCTOR')")
    public Prescription addPrescription(@RequestBody @Valid PrescriptionDTO prescriptionDto) {
        return prescriptionService.addPrescription(prescriptionDto);
    }

    
    @PutMapping("/update")
    @PreAuthorize("hasAuthority('DOCTOR')")
    public Prescription updatePrescription(@RequestBody @Valid PrescriptionDTO prescriptionDto) {
        return prescriptionService.updatePrescription(prescriptionDto);
    }

   
    @GetMapping("/get/{id}")
    @PreAuthorize("hasAnyAuthority('PATIENT', 'DOCTOR', 'ADMIN')")
    public PrescriptionDTO getRecordById(@PathVariable int id) {
        return prescriptionService.getRecordById(id);
    }

  
    @GetMapping("/get/consultation/{consultationId}")
    @PreAuthorize("hasAnyAuthority('PATIENT', 'DOCTOR', 'ADMIN')")
    public List<Prescription> getByConsultation(@PathVariable int consultationId) {
        return prescriptionService.getByConsultation(consultationId);
    }

  
    @GetMapping("/get/medicine/{medicineId}")
    @PreAuthorize("hasAnyAuthority('DOCTOR', 'ADMIN')")
    public List<Prescription> getMedicineByPrescription(@PathVariable int medicineId) {
        return prescriptionService.getMedicineByPrescription(medicineId);
    }

 
    @DeleteMapping("/detele/dosage/{dosage}")
    @PreAuthorize("hasAuthority('ADMIN')")
    public String deletePrescription(@PathVariable String dosage) {
        prescriptionService.deletePrescription(dosage);
        return "Prescription records matching dosage '" + dosage + "' deleted successfully.";
    }
}