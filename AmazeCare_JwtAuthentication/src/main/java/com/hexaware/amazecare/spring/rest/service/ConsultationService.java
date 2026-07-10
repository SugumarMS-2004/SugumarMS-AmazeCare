package com.hexaware.amazecare.spring.rest.service;

import java.util.List;
import java.time.LocalDateTime;
import com.hexaware.amazecare.spring.rest.entity.Consultation;
import com.hexaware.amazecare.spring.rest.entity.Prescription;
import com.hexaware.amazecare.spring.rest.dto.ConsultationDTO;

public interface ConsultationService {
    
    public Consultation saveConsultation(ConsultationDTO consultationDto);
    
    public Consultation updateConsultation(int consultationId,LocalDateTime consultationDate);
    
    public ConsultationDTO getConsultationByAppointment(int appointmentId);
    
    public List<Consultation> getConsultationsByDiagnosis(String diagnosis);
    
    public List<Consultation> getAllConsultations();
    
    public void deleteConsultation(int consultationId);
}