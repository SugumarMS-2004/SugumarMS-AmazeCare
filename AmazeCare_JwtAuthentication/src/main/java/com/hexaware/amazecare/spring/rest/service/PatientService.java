package com.hexaware.amazecare.spring.rest.service;

import java.util.List;
import java.time.LocalDate;
import java.time.LocalDateTime;
import com.hexaware.amazecare.spring.rest.entity.Patient;
import com.hexaware.amazecare.spring.rest.dto.PatientDTO;

public interface PatientService {
    
    public Patient signUp(PatientDTO patientDto);
    
    public Patient updatePatientProfile(PatientDTO patientDto);
    
    List<Patient> searchPatientsByName(String fullName);
    
    public PatientDTO getPatientProfile(int patientId); 
    
    public List<Patient> getAllPatients();
    
    public void deletePatientProfile(String fullName);
}