package com.hexaware.amazecare.spring.rest.repository;

import java.util.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.hexaware.amazecare.spring.rest.entity.Prescription;

@Repository
public interface PrescriptionRepository extends JpaRepository<Prescription, Integer> {
    
   
    public List<Prescription> findByConsultationConsultationId(int consultationId);
    
   
    public List<Prescription> findByMedicineMedicineId(int medicineId);
    
    
    public void deleteByDosage(String dosage);
}