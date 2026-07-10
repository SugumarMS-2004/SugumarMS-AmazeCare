package com.hexaware.amazecare.spring.rest.serviceimpl;


import java.util.List;

import java.time.LocalDateTime;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.hexaware.amazecare.spring.rest.entity.Consultation;
import com.hexaware.amazecare.spring.rest.entity.Appointment;
import com.hexaware.amazecare.spring.rest.entity.Prescription;
import com.hexaware.amazecare.spring.rest.dto.ConsultationDTO;
import com.hexaware.amazecare.spring.rest.repository.ConsultationRepository;
import com.hexaware.amazecare.spring.rest.service.ConsultationService;
import com.hexaware.amazecare.spring.rest.repository.AppointmentRepository;

@Service
@Transactional
public class ConsultationServiceImpl implements ConsultationService {

    @Autowired
    private ConsultationRepository consultationRepository;

    @Autowired
    private AppointmentRepository appointmentRepository;

    @Override
    public Consultation saveConsultation(ConsultationDTO consultationDto) {
        Consultation consultation = new Consultation();
        
        Appointment appointment = appointmentRepository.findById(consultationDto.getAppointmentId())
                .orElseThrow(() -> new RuntimeException("Appointment not found with ID: " + consultationDto.getAppointmentId()));
        
        
        consultation.setAppointment(appointment);
        consultation.setCurrentSymptoms(consultationDto.getCurrentSymptoms());
        consultation.setPhysicalExamination(consultationDto.getPhysicalExamination());
        consultation.setTreatmentPlan(consultationDto.getTreatmentPlan());
        consultation.setDiagnosis(consultationDto.getDiagnosis());
        consultation.setRecommendedTests(consultationDto.getRecommendedTests());
        consultation.setConsultationDate(LocalDateTime.now());
        
        return consultationRepository.save(consultation);
    }

    @Override
    public Consultation updateConsultation(int consultationId, LocalDateTime consultationDate) {

        Consultation consultation = consultationRepository.findById(consultationId)
                .orElseThrow(() -> new RuntimeException("Consultation not found with ID: " + consultationId));
                        
        consultation.setConsultationDate(consultationDate);
        return consultationRepository.save(consultation);
    }

    @Override
    public ConsultationDTO getConsultationByAppointment(int appointmentId) {
        Consultation consultation = consultationRepository.findByAppointmentAppointmentId(appointmentId)
                .orElseThrow(() -> new RuntimeException("Consultation record not found for Appointment ID: " + appointmentId));
        
        ConsultationDTO consultationDto = new ConsultationDTO();

        consultationDto.setAppointmentId(consultation.getAppointment().getAppointmentId());                
        consultationDto.setCurrentSymptoms(consultation.getCurrentSymptoms());                
        consultationDto.setPhysicalExamination(consultation.getPhysicalExamination());                
        consultationDto.setTreatmentPlan(consultation.getTreatmentPlan());              
        consultationDto.setDiagnosis(consultation.getDiagnosis());               
        consultationDto.setRecommendedTests(consultation.getRecommendedTests());               
       

        return consultationDto;
    }

    @Override
    public List<Consultation> getConsultationsByDiagnosis(String diagnosis) {
        return consultationRepository.findByDiagnosis(diagnosis);
    }

   

    @Override
    public List<Consultation> getAllConsultations() {
        return consultationRepository.findAll();
    }

    @Override
    public void deleteConsultation(int consultationId) {
        
        consultationRepository.deleteById(consultationId);
    }
}