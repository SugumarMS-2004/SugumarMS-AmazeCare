package com.hexaware.amazecare.spring.rest.service;

import java.util.List;

import com.hexaware.amazecare.spring.rest.dto.AppointmentDTO;
import com.hexaware.amazecare.spring.rest.dto.DoctorDTO;
import com.hexaware.amazecare.spring.rest.dto.PatientDTO;
import com.hexaware.amazecare.spring.rest.entity.Admin;
import com.hexaware.amazecare.spring.rest.entity.Appointment;
import com.hexaware.amazecare.spring.rest.entity.Doctor;
import com.hexaware.amazecare.spring.rest.entity.Patient;


public interface AdminService {
    
    
    
    public Doctor addDoctor(DoctorDTO doctorDto);
    public Doctor updateDoctor(DoctorDTO doctorDto);
    public void deleteDoctor(int id);
    public DoctorDTO getDoctorById(int id);
    public List<Doctor> getAllDoctors();
    
    public Patient addPatient(PatientDTO patientDto);
    public Patient updatePatient(PatientDTO patientDto);
    public void deletePatient(int id);
    public PatientDTO getPatientById(int id);
    public List<Patient> getAllPatients();
    
    
    public Appointment addAppointment(AppointmentDTO appointmentDto);
    public Appointment updateAppointment(AppointmentDTO appointmentDto);
    public void deleteAppointment(int id);
    public AppointmentDTO getAppointmentById(int id);
    public List<Appointment> getAllAppointments();
    
    public List<Object[]> getReportSummary();
}