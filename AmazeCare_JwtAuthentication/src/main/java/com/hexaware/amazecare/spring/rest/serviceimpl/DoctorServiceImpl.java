package com.hexaware.amazecare.spring.rest.serviceimpl;


import java.time.LocalDateTime;
import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.hexaware.amazecare.spring.rest.entity.Doctor;
import com.hexaware.amazecare.spring.rest.dto.DoctorDTO;
import com.hexaware.amazecare.spring.rest.repository.DoctorRepository;
import com.hexaware.amazecare.spring.rest.service.DoctorService;

@Service
@Transactional
public class DoctorServiceImpl implements DoctorService {

    @Autowired
    private DoctorRepository doctorRepository;

    @Override
    public Doctor registerDoctor(DoctorDTO doctorDto) {
        Doctor doctor = new Doctor();
        
        doctor.setFullName(doctorDto.getFullName());
        doctor.setEmail(doctorDto.getEmail());
        doctor.setSpecialty(doctorDto.getSpecialty());
        doctor.setQualification(doctorDto.getQualification());
        doctor.setDesignation(doctorDto.getDesignation());
        doctor.setExperienceYears(doctorDto.getExperienceYears());
        doctor.setCreatedAt(LocalDateTime.now());
        
        return doctorRepository.save(doctor);
    }

    

    @Override
    public Doctor updateDoctor(DoctorDTO doctorDto) {
        Doctor existingDoctor = new Doctor();
        existingDoctor.setFullName(doctorDto.getFullName());
        existingDoctor.setEmail(doctorDto.getEmail());
        existingDoctor.setSpecialty(doctorDto.getSpecialty());
        existingDoctor.setQualification(doctorDto.getQualification());
        existingDoctor.setDesignation(doctorDto.getDesignation());
        existingDoctor.setExperienceYears(doctorDto.getExperienceYears());
        existingDoctor.setCreatedAt(LocalDateTime.now());
        return doctorRepository.save(existingDoctor);
    }

    @Override
    public DoctorDTO getDoctorProfile(int doctorId) {
        
        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() -> new RuntimeException("Doctor profile fetch failed! Record not found for ID: " + doctorId));
        
        DoctorDTO doctorDto = new DoctorDTO();
        
        doctorDto.setFullName(doctor.getFullName());
        doctorDto.setEmail(doctor.getEmail());
        doctorDto.setSpecialty(doctor.getSpecialty());
        doctorDto.setQualification(doctor.getQualification());
        doctorDto.setDesignation(doctor.getDesignation());
        doctorDto.setExperienceYears(doctor.getExperienceYears());
        doctorDto.setCreatedAt(LocalDateTime.now());

        return doctorDto;
    }

    @Override
    public List<Doctor> getDoctorsBySpecialty(String specialty) {
        return doctorRepository.findBySpecialty(specialty);
    }

    @Override
    public List<Doctor> getAllActiveDoctors() {
        return doctorRepository.findAll();
    }

    @Override
    public void deleteDoctor(int id) {

        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Doctor not found"));

        doctorRepository.delete(doctor);
    }
}