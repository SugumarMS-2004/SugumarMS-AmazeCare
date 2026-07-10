package com.hexaware.amazecare.spring.rest.repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.hexaware.amazecare.spring.rest.entity.Consultation;

@Repository
public interface ConsultationRepository extends JpaRepository<Consultation, Integer> {
    
    
    public Optional<Consultation> findByAppointmentAppointmentId(int appointmentId);
    
    
    public List<Consultation> findByDiagnosis(String diagnosis);
}