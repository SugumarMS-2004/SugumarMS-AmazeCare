package com.hexaware.amazecare.spring.rest.restcontroller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.hexaware.amazecare.spring.rest.dto.ConsultationDTO;
import com.hexaware.amazecare.spring.rest.entity.Consultation;
import com.hexaware.amazecare.spring.rest.service.ConsultationService;

import jakarta.validation.Valid;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/consultations")
public class ConsultationRestController {

    @Autowired
    private ConsultationService consultationService;

    
    @PostMapping("/add")
    @PreAuthorize("hasAuthority('DOCTOR')")
    public Consultation saveConsultation(@RequestBody @Valid ConsultationDTO consultationDto) {
        return consultationService.saveConsultation(consultationDto);
    }

    
    @PutMapping("/update/{id}/date")
    @PreAuthorize("hasAuthority('DOCTOR')")
    public Consultation updateConsultation(@PathVariable int id,
                                           @RequestBody LocalDateTime consultationDate) {
        return consultationService.updateConsultation(id, consultationDate);
    }

    
    @GetMapping("/get/appointment/{appointmentId}")
    @PreAuthorize("hasAnyAuthority('PATIENT', 'DOCTOR', 'ADMIN')")
    public ConsultationDTO getConsultationByAppointment(@PathVariable int appointmentId) {
        return consultationService.getConsultationByAppointment(appointmentId);
    }

    
    @GetMapping("/search/{diagnosis}")
    @PreAuthorize("hasAnyAuthority('DOCTOR', 'ADMIN')")
    public List<Consultation> getConsultationsByDiagnosis(@PathVariable String diagnosis) {
        return consultationService.getConsultationsByDiagnosis(diagnosis);
    }

   
    @GetMapping("/getall")
    @PreAuthorize("hasAuthority('ADMIN')")
    public List<Consultation> getAllConsultations() {
        return consultationService.getAllConsultations();
    }

    
    @DeleteMapping("/delete/{id}")
    @PreAuthorize("hasAuthority('ADMIN')")
    public String deleteConsultation(@PathVariable int id) {
        consultationService.deleteConsultation(id);
        return "Consultation file removed successfully.";
    }
}