package com.hexaware.amazecare.spring.rest.serviceimpl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.hexaware.amazecare.spring.rest.entity.Appointment;
import com.hexaware.amazecare.spring.rest.entity.Patient;
import com.hexaware.amazecare.spring.rest.entity.Doctor;
import com.hexaware.amazecare.spring.rest.dto.AppointmentDTO;
import com.hexaware.amazecare.spring.rest.repository.AppointmentRepository;
import com.hexaware.amazecare.spring.rest.repository.PatientRepository;
import com.hexaware.amazecare.spring.rest.service.AppointmentService;
import com.hexaware.amazecare.spring.rest.repository.DoctorRepository;

@Service
@Transactional
public class AppointmentServiceImpl implements AppointmentService {

    @Autowired
    private AppointmentRepository appointmentRepository;

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private DoctorRepository doctorRepository;

    @Override
    public Appointment scheduleAppointment(AppointmentDTO appointmentDto) {
        Appointment appointment = new Appointment();
        
        Patient patient = patientRepository.findById(appointmentDto.getPatientId())
                .orElseThrow(() -> new RuntimeException("Patient profile not found for ID: " + appointmentDto.getPatientId()));
        
        Doctor doctor = doctorRepository.findById(appointmentDto.getDoctorId())
                .orElseThrow(() -> new RuntimeException("Doctor profile not found for ID: " + appointmentDto.getDoctorId()));
        
        appointment.setPatient(patient);
        appointment.setDoctor(doctor);
        appointment.setAppointmentDate(appointmentDto.getAppointmentDate());
        appointment.setVisitType(appointmentDto.getVisitType());
        appointment.setSymptomsDescription(appointmentDto.getSymptomsDescription());
        appointment.setStatus(appointmentDto.getStatus() != null ? appointmentDto.getStatus() : "PENDING");

        return appointmentRepository.save(appointment);
    }

    @Override
    public Appointment updateAppointmentStatus(int appointmentId, String status) {
        Appointment existingAppointment = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new RuntimeException("Appointment record not found for ID: " + appointmentId));
        
        existingAppointment.setStatus(status);
        return appointmentRepository.save(existingAppointment);
    }

    @Override
    public List<Appointment> getAppointmentsByPatient(int patientId) {
        return appointmentRepository.findByPatientPatientId(patientId);
    }

    @Override
    public List<Appointment> getAppointmentsByDoctor(int doctorId) {
        return appointmentRepository.findByDoctorDoctorId(doctorId);
    }

    @Override
    public List<Appointment> getAppointmentsBySymptoms(String symptoms) {
        return appointmentRepository.findBySymptomsDescription(symptoms);
    }

    @Override
    public List<Appointment> getAllAppointments() {
        return appointmentRepository.findAll();
    }

    @Override
    public void deleteAppointment(int appointmentId) {
        Appointment appointment = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new RuntimeException("Appointment record not found for ID: " + appointmentId));
        
        if (appointment.getConsultation() != null) {
            appointment.getConsultation().setAppointment(null);
        }
        
        appointment.setPatient(null);
        appointment.setDoctor(null);
        
        appointmentRepository.delete(appointment);
    }
}