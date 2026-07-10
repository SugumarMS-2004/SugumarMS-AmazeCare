package com.hexaware.amazecare.spring.rest.restcontroller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.hexaware.amazecare.spring.rest.dto.MedicalRecordDTO;
import com.hexaware.amazecare.spring.rest.entity.MedicalRecord;
import com.hexaware.amazecare.spring.rest.service.MedicalRecordService;

import jakarta.validation.Valid;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/medical-records")
public class MedicalRecordRestController {

    @Autowired
    private MedicalRecordService medicalRecordService;

  
    @PostMapping("/log")
    @PreAuthorize("hasAuthority('DOCTOR')")
    public MedicalRecord logMedicalRecord(@RequestBody @Valid MedicalRecordDTO medicalRecordDto) {
        return medicalRecordService.logMedicalRecord(medicalRecordDto);
    }

  
    @PutMapping("/update/{id}/date")
    @PreAuthorize("hasAuthority('DOCTOR')")
    public MedicalRecord updateMedicalRecord(@PathVariable int id,
                                             @RequestBody LocalDateTime recordDate) {
        return medicalRecordService.updateMedicalRecord(id, recordDate);
    }

   
    @GetMapping("/get/{id}")
    @PreAuthorize("hasAnyAuthority('PATIENT', 'DOCTOR', 'ADMIN')")
    public MedicalRecordDTO getRecordById(@PathVariable int id) {
        return medicalRecordService.getRecordById(id);
    }

    
    @GetMapping("/get/patient/{patientId}")
    @PreAuthorize("hasAnyAuthority('PATIENT', 'DOCTOR', 'ADMIN')")
    public List<MedicalRecord> getRecordsByPatient(@PathVariable int patientId) {
        return medicalRecordService.getRecordsByPatient(patientId);
    }


    @GetMapping("/get/doctor/{doctorId}")
    @PreAuthorize("hasAnyAuthority('DOCTOR', 'ADMIN')")
    public List<MedicalRecord> getRecordsByDoctor(@PathVariable int doctorId) {
        return medicalRecordService.getRecordsByDoctor(doctorId);
    }

   
    @GetMapping("/getall")
    @PreAuthorize("hasAuthority('ADMIN')")
    public List<MedicalRecord> getAllMedicalRecords() {
        return medicalRecordService.getAllMedicalRecords();
    }


    @DeleteMapping("/delete/{id}")
    @PreAuthorize("hasAuthority('ADMIN')")
    public String deleteMedicalRecord(@PathVariable int id) {
        medicalRecordService.deleteMedicalRecord(id);
        return "Medical record deleted successfully.";
    }
}