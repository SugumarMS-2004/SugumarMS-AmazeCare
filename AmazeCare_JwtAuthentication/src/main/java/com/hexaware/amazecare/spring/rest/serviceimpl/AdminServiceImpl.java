package com.hexaware.amazecare.spring.rest.serviceimpl;

import java.time.LocalDateTime;
import java.util.List;

import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.hexaware.amazecare.spring.rest.entity.Admin;
import com.hexaware.amazecare.spring.rest.entity.Appointment;
import com.hexaware.amazecare.spring.rest.entity.Doctor;
import com.hexaware.amazecare.spring.rest.entity.Patient;

import com.hexaware.amazecare.spring.rest.dto.DoctorDTO;
import com.hexaware.amazecare.spring.rest.dto.PatientDTO;
import com.hexaware.amazecare.spring.rest.dto.AppointmentDTO;

import com.hexaware.amazecare.spring.rest.repository.AdminRepository;
import com.hexaware.amazecare.spring.rest.repository.DoctorRepository;
import com.hexaware.amazecare.spring.rest.repository.PatientRepository;
import com.hexaware.amazecare.spring.rest.service.AdminService;
import com.hexaware.amazecare.spring.rest.repository.AppointmentRepository;

@Service
@Transactional
public class AdminServiceImpl implements AdminService {

    @Autowired
    private AdminRepository adminRepository;

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private AppointmentRepository appointmentRepository;

   
    

    @Override
    public Doctor addDoctor(DoctorDTO doctorDto) {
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
    public void deleteDoctor(int id) {
        
        doctorRepository.deleteById(id);
    }

    @Override
    public DoctorDTO getDoctorById(int id) {

        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Doctor not found with ID: " + id));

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
    public List<Doctor> getAllDoctors() {
        return  doctorRepository.findAll();
    }

   

    @Override
    public Patient addPatient(PatientDTO patientDto) {
        Patient patient = new Patient();
        
        patient.setFullName(patientDto.getFullName());
        patient.setEmail(patientDto.getEmail());
        patient.setMobileNumber(patientDto.getMobileNumber());
        patient.setDateOfBirth(patientDto.getDateOfBirth());
        patient.setGender(patientDto.getGender());
        patient.setCreatedAt(LocalDateTime.now());
        return patientRepository.save(patient);
    }

    @Override
    public Patient updatePatient(PatientDTO patientDto) {
    	Patient patient = new Patient();
    	
        patient.setFullName(patientDto.getFullName());
        patient.setEmail(patientDto.getEmail());
        patient.setMobileNumber(patientDto.getMobileNumber());
        patient.setDateOfBirth(patientDto.getDateOfBirth());
        patient.setGender(patientDto.getGender());
        patient.setCreatedAt(LocalDateTime.now());
        return patientRepository.save(patient);
    }

    @Override
    public void deletePatient(int id) {
        
        patientRepository.deleteById(id);
    }

    @Override
    public PatientDTO getPatientById(int id) {

        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Patient not found with ID: " + id));

        PatientDTO patientDto = new PatientDTO();
        
        patientDto.setFullName(patient.getFullName());
        patientDto.setEmail(patient.getEmail());
        patientDto.setMobileNumber(patient.getMobileNumber());
        patientDto.setDateOfBirth(patient.getDateOfBirth());
        patientDto.setGender(patient.getGender());
        patientDto.setCreatedAt(LocalDateTime.now());

        return patientDto;
    }

    @Override
    public List<Patient> getAllPatients() {
        return patientRepository.findAll();
    }

  

    @Override
    public Appointment addAppointment(AppointmentDTO appointmentDto) {
        Appointment appointment = new Appointment();
        
        Patient patient = patientRepository.findById(appointmentDto.getPatientId())
                .orElseThrow(() -> new RuntimeException("Patient not found with ID: " + appointmentDto.getPatientId()));
        Doctor doctor = doctorRepository.findById(appointmentDto.getDoctorId())
                .orElseThrow(() -> new RuntimeException("Doctor not found with ID: " + appointmentDto.getDoctorId()));
             
        appointment.setPatient(patient);
        appointment.setDoctor(doctor);
        
        appointment.setAppointmentDate(appointmentDto.getAppointmentDate());
        appointment.setVisitType(appointmentDto.getVisitType());
        appointment.setSymptomsDescription(appointmentDto.getSymptomsDescription());
        appointment.setStatus(appointmentDto.getStatus());
        
        return appointmentRepository.save(appointment);
    }

    @Override
    public Appointment updateAppointment(AppointmentDTO appointmentDto) {
    	 Appointment appointment = new Appointment();
         
         Patient patient = patientRepository.findById(appointmentDto.getPatientId())
                 .orElseThrow(() -> new RuntimeException("Patient not found with ID: " + appointmentDto.getPatientId()));
         Doctor doctor = doctorRepository.findById(appointmentDto.getDoctorId())
                 .orElseThrow(() -> new RuntimeException("Doctor not found with ID: " + appointmentDto.getDoctorId()));
                 
         
         appointment.setPatient(patient);
         appointment.setDoctor(doctor);
         
         appointment.setAppointmentDate(appointmentDto.getAppointmentDate());
         appointment.setVisitType(appointmentDto.getVisitType());
         appointment.setSymptomsDescription(appointmentDto.getSymptomsDescription());
         appointment.setStatus(appointmentDto.getStatus());
         
         return appointmentRepository.save(appointment);
    }

    @Override
    public void deleteAppointment(int id) {
        
        appointmentRepository.deleteById(id);
    }

    @Override
    public AppointmentDTO getAppointmentById(int id) {

        Appointment appt = appointmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Appointment not found with ID: " + id));

        AppointmentDTO appointmentDto = new AppointmentDTO();
        
        appointmentDto.setPatientId(appt.getPatient().getPatientId());
        appointmentDto.setDoctorId(appt.getDoctor().getDoctorId());
        appointmentDto.setAppointmentDate(appt.getAppointmentDate());
        appointmentDto.setVisitType(appt.getVisitType());
        appointmentDto.setSymptomsDescription(appt.getSymptomsDescription());
        appointmentDto.setStatus(appt.getStatus());

        return appointmentDto;
    }
    
    
    @Override
    public List<Appointment> getAllAppointments() {
        return appointmentRepository.findAll();
    }

    

    @Override
    public List<Object[]> getReportSummary() {
        return appointmentRepository.getReportSummary();
    }

	
}