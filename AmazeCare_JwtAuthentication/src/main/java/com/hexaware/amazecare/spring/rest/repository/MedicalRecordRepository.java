package com.hexaware.amazecare.spring.rest.repository;

import java.util.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.hexaware.amazecare.spring.rest.entity.MedicalRecord;

@Repository
public interface MedicalRecordRepository extends JpaRepository<MedicalRecord, Integer> {
    
   
    public List<MedicalRecord> findByPatientPatientId(int patientId);
    
    
    public List<MedicalRecord> findByDoctorDoctorId(int doctorId);
}