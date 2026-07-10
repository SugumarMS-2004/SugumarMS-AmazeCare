package com.hexaware.amazecare.spring.rest.serviceimpl;


import java.util.List;
import java.time.LocalDateTime;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.hexaware.amazecare.spring.rest.entity.MedicalRecord;
import com.hexaware.amazecare.spring.rest.entity.Patient;
import com.hexaware.amazecare.spring.rest.entity.Doctor;
import com.hexaware.amazecare.spring.rest.entity.Consultation;
import com.hexaware.amazecare.spring.rest.dto.MedicalRecordDTO;

import com.hexaware.amazecare.spring.rest.repository.MedicalRecordRepository;
import com.hexaware.amazecare.spring.rest.repository.PatientRepository;
import com.hexaware.amazecare.spring.rest.service.MedicalRecordService;
import com.hexaware.amazecare.spring.rest.repository.DoctorRepository;
import com.hexaware.amazecare.spring.rest.repository.ConsultationRepository;

@Service
@Transactional
public class MedicalRecordServiceImpl implements MedicalRecordService {

    @Autowired
    private MedicalRecordRepository medicalRecordRepository;

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private ConsultationRepository consultationRepository;

    @Override
    public MedicalRecord logMedicalRecord(MedicalRecordDTO medicalRecordDto) {
        MedicalRecord record = new MedicalRecord();
        
        
        Patient patient = patientRepository.findById(medicalRecordDto.getPatientId())
                .orElseThrow(() -> new RuntimeException("Patient profile not found for ID: " + medicalRecordDto.getPatientId()));
        
        Doctor doctor = doctorRepository.findById(medicalRecordDto.getDoctorId())
                .orElseThrow(() -> new RuntimeException("Doctor profile not found for ID: " + medicalRecordDto.getDoctorId()));
        
        Consultation consultation = consultationRepository.findById(medicalRecordDto.getConsultationId())
                .orElseThrow(() -> new RuntimeException("Consultation session not found for ID: " + medicalRecordDto.getConsultationId()));
        
        record.setPatient(patient);
        record.setDoctor(doctor);
        record.setConsultation(consultation);
        record.setRecordDate(LocalDateTime.now()); 

        return medicalRecordRepository.save(record);
    }

    @Override
    public MedicalRecord updateMedicalRecord(int recordId,LocalDateTime recordDate) {                                            
        MedicalRecord record = medicalRecordRepository.findById(recordId)
                .orElseThrow(() -> new RuntimeException("Medical record not found with ID: " + recordId));
                        
        record.setRecordDate(recordDate);
        return medicalRecordRepository.save(record);
    }

    @Override
    public MedicalRecordDTO getRecordById(int recordId) {
        MedicalRecord record = medicalRecordRepository.findById(recordId)
                .orElseThrow(() -> new RuntimeException("Medical record fetch failed! Record not found for ID: " + recordId));
        MedicalRecordDTO medicalRecordDto = new MedicalRecordDTO();
        
        medicalRecordDto.setPatientId(record.getPatient().getPatientId());
        medicalRecordDto.setDoctorId(record.getDoctor().getDoctorId());
        medicalRecordDto.setConsultationId(record.getConsultation().getConsultationId());
        medicalRecordDto.setRecordDate(LocalDateTime.now());

        return medicalRecordDto;
    }

    @Override
    public List<MedicalRecord> getRecordsByPatient(int patientId) {
        return medicalRecordRepository.findByPatientPatientId(patientId);
    }

    @Override
    public List<MedicalRecord> getRecordsByDoctor(int doctorId) {
        return medicalRecordRepository.findByDoctorDoctorId(doctorId);
    }

    @Override
    public List<MedicalRecord> getAllMedicalRecords() {
        return medicalRecordRepository.findAll();
    }

    @Override
    public void deleteMedicalRecord(int recordId) {
        
        medicalRecordRepository.deleteById(recordId);
    }
}