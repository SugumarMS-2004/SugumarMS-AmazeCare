package com.hexaware.amazecare.spring.rest.restcontroller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.hexaware.amazecare.spring.rest.dto.AppointmentDTO;
import com.hexaware.amazecare.spring.rest.entity.Appointment;
import com.hexaware.amazecare.spring.rest.service.AppointmentService;

import jakarta.validation.Valid;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/appointments")
public class AppointmentRestController {

    @Autowired
    private AppointmentService appointmentService;


    @PostMapping("/schedule")
    @PreAuthorize("hasAuthority('PATIENT')")
    public Appointment scheduleAppointment(@RequestBody @Valid AppointmentDTO appointmentDto) {
        return appointmentService.scheduleAppointment(appointmentDto);
    }

   
    @PutMapping("/update/{id}/status/{status}")
    @PreAuthorize("hasAuthority('DOCTOR')")
    public Appointment updateAppointmentStatus(@PathVariable int id, @PathVariable String status) {
        return appointmentService.updateAppointmentStatus(id, status);
    }

   
    @GetMapping("/get/patient/{patientId}")
    @PreAuthorize("hasAnyAuthority('PATIENT', 'DOCTOR', 'ADMIN')")
    public List<Appointment> getAppointmentsByPatient(@PathVariable int patientId) {
        return appointmentService.getAppointmentsByPatient(patientId);
    }

   
    @GetMapping("/get/doctor/{doctorId}")
    @PreAuthorize("hasAnyAuthority('DOCTOR', 'ADMIN')")
    public List<Appointment> getAppointmentsByDoctor(@PathVariable int doctorId) {
        return appointmentService.getAppointmentsByDoctor(doctorId);
    }

   
    @GetMapping("/search/{symptoms}")
    @PreAuthorize("hasAnyAuthority('DOCTOR', 'ADMIN')")
    public List<Appointment> getAppointmentsBySymptoms(@PathVariable String symptoms) {
        return appointmentService.getAppointmentsBySymptoms(symptoms);
    }

   
    @GetMapping("/getall")
    @PreAuthorize("hasAuthority('ADMIN')")
    public List<Appointment> getAllAppointments() {
        return appointmentService.getAllAppointments();
    }

    
    @DeleteMapping("/delete/{id}")
    @PreAuthorize("hasAuthority('ADMIN')")
    public String deleteAppointment(@PathVariable int id) {
        appointmentService.deleteAppointment(id);
        return "Appointment cancelled and deleted successfully.";
    }
}