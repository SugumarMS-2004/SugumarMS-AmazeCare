package com.hexaware.amazecare.spring.rest.restcontroller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.hexaware.amazecare.spring.rest.entity.Admin;
import com.hexaware.amazecare.spring.rest.entity.Appointment;
import com.hexaware.amazecare.spring.rest.entity.Doctor;
import com.hexaware.amazecare.spring.rest.entity.Patient;

import com.hexaware.amazecare.spring.rest.dto.DoctorDTO;
import com.hexaware.amazecare.spring.rest.dto.PatientDTO;
import com.hexaware.amazecare.spring.rest.dto.AppointmentDTO;
import com.hexaware.amazecare.spring.rest.service.AdminService;

import jakarta.validation.Valid;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/admin")
@PreAuthorize("hasAuthority('ADMIN')") 
public class AdminRestController {

    @Autowired
    private AdminService adminService;

    @PostMapping("/add/doctors")
    public Doctor addDoctor(@RequestBody @Valid DoctorDTO doctorDto) {
        return adminService.addDoctor(doctorDto);
    }

    @PutMapping("/update/doctors")
    public Doctor updateDoctor(@RequestBody @Valid DoctorDTO doctorDto) {
        return adminService.updateDoctor(doctorDto);
    }

    @DeleteMapping("/doctors/{id}")
    public String deleteDoctor(@PathVariable int id) {
        adminService.deleteDoctor(id);
        return "Doctor deleted successfully.";
    }

    @GetMapping("/doctors/{id}")
    public DoctorDTO getDoctorById(@PathVariable int id) {
        return adminService.getDoctorById(id);
    }

    @GetMapping("/getall/doctors")
    public List<Doctor> getAllDoctors() {
        return adminService.getAllDoctors();
    }

    @PostMapping("/add/patients")
    public Patient addPatient(@RequestBody @Valid PatientDTO patientDto) {
        return adminService.addPatient(patientDto);
    }

    @PutMapping("/update/patients")
    public Patient updatePatient(@RequestBody @Valid PatientDTO patientDto) {
        return adminService.updatePatient(patientDto);
    }

    @DeleteMapping("/patients/{id}")
    public String deletePatient(@PathVariable int id) {
        adminService.deletePatient(id);
        return "Patient profile deleted successfully.";
    }

    @GetMapping("/patients/{id}")
    public PatientDTO getPatientById(@PathVariable int id) {
        return adminService.getPatientById(id);
    }

    @GetMapping("/getall/patients")
    public List<Patient> getAllPatients() {
        return adminService.getAllPatients();
    }

    @PostMapping("/add/appointments")
    public Appointment addAppointment(@RequestBody @Valid AppointmentDTO appointmentDto) {
        return adminService.addAppointment(appointmentDto);
    }

    @PutMapping("/update/appointments")
    public Appointment updateAppointment(@RequestBody @Valid AppointmentDTO appointmentDto) {
        return adminService.updateAppointment(appointmentDto);
    }

    @DeleteMapping("/appointments/{id}")
    public String deleteAppointment(@PathVariable int id) {
        adminService.deleteAppointment(id);
        return "Appointment record deleted successfully.";
    }

    @GetMapping("/appointments/{id}")
    public AppointmentDTO getAppointmentById(@PathVariable int id) {
        return adminService.getAppointmentById(id);
    }

    @GetMapping("/getall/appointments")
    public List<Appointment> getAllAppointments() {
        return adminService.getAllAppointments();
    }

    @GetMapping("/reports/summary")
    public List<Object[]> getReportSummary() {
        return adminService.getReportSummary();
    }
}