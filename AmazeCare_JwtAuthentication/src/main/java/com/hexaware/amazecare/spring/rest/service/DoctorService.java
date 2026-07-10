package com.hexaware.amazecare.spring.rest.service;

import java.util.List;
import java.time.LocalDateTime;
import com.hexaware.amazecare.spring.rest.entity.Doctor;
import com.hexaware.amazecare.spring.rest.dto.DoctorDTO;

public interface DoctorService {
    
    public Doctor registerDoctor(DoctorDTO doctorDto);
    
    public Doctor updateDoctor(DoctorDTO doctorDto);
       
    public DoctorDTO getDoctorProfile(int doctorId);
       
    public List<Doctor> getDoctorsBySpecialty(String specialty);
    
    public List<Doctor> getAllActiveDoctors();
    
    public void deleteDoctor(int doctorId);
}