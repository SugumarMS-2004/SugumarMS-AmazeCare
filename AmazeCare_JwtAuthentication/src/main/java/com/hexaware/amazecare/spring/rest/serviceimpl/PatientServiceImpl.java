package com.hexaware.amazecare.spring.rest.serviceimpl;


import java.util.List;

import java.time.LocalDate;
import java.time.LocalDateTime;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.hexaware.amazecare.spring.rest.entity.Patient;
import com.hexaware.amazecare.spring.rest.dto.PatientDTO;
import com.hexaware.amazecare.spring.rest.repository.PatientRepository;
import com.hexaware.amazecare.spring.rest.service.PatientService;

@Service
@Transactional
public class PatientServiceImpl implements PatientService {

    @Autowired
    private PatientRepository patientRepository;

    @Override
    public Patient signUp(PatientDTO patientDto) {
        Patient patient = new Patient();
        
       
        patient.setFullName(patientDto.getFullName());
        patient.setEmail(patientDto.getEmail());
        patient.setMobileNumber(patientDto.getMobileNumber());
        patient.setDateOfBirth(patientDto.getDateOfBirth());
        patient.setGender(patientDto.getGender());
        patient.setCreatedAt(LocalDateTime.now());
        
        return patientRepository.save(patient);
    }

    @Override
    public Patient updatePatientProfile(PatientDTO patientDto) {
        
        Patient patient = new Patient();
        
        
        patient.setFullName(patientDto.getFullName());
        patient.setEmail(patientDto.getEmail());
        patient.setMobileNumber(patientDto.getMobileNumber());
        patient.setDateOfBirth(patientDto.getDateOfBirth());
        patient.setGender(patientDto.getGender());
        patient.setCreatedAt(LocalDateTime.now());
        
        return patientRepository.save(patient);
    }
    
    @Override
    
    public List<Patient> searchPatientsByName(String fullName) {
        return patientRepository.findByFullNameContainingIgnoreCase(fullName);
    }

    @Override
    public PatientDTO getPatientProfile(int patientId) {
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new RuntimeException("Patient record fetch failed! Profile not found for ID: " + patientId));
        
        PatientDTO patientDto = new PatientDTO();
        
        patientDto.setFullName(patient.getFullName());
        patientDto.setEmail(patient.getEmail());
        patientDto.setMobileNumber(patient.getMobileNumber());
        patientDto.setDateOfBirth(patient.getDateOfBirth());
        patientDto.setGender(patient.getGender());
        patient.setCreatedAt(LocalDateTime.now());

        return patientDto;
    }

    @Override
    public List<Patient> getAllPatients() {
        return patientRepository.findAll();
    }

    @Override
    public void deletePatientProfile(String fullName) {
        
        patientRepository.deleteByFullName(fullName);
    }
}