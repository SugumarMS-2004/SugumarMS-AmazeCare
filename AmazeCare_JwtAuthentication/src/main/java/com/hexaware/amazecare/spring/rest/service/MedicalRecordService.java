package com.hexaware.amazecare.spring.rest.service;

import java.util.List;
import java.time.LocalDateTime;
import com.hexaware.amazecare.spring.rest.entity.MedicalRecord;
import com.hexaware.amazecare.spring.rest.dto.MedicalRecordDTO;

public interface MedicalRecordService {
    
    public MedicalRecord logMedicalRecord(MedicalRecordDTO medicalRecordDto);
    
    public MedicalRecord updateMedicalRecord(int recordId,LocalDateTime recordDate);
    
    public MedicalRecordDTO getRecordById(int recordId);
    
    public List<MedicalRecord> getRecordsByPatient(int patientId);
    
    public List<MedicalRecord> getRecordsByDoctor(int doctorId);
    
    public List<MedicalRecord> getAllMedicalRecords();
    
    public void deleteMedicalRecord(int recordId);
}