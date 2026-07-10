package com.hexaware.amazecare.spring.rest.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import com.hexaware.amazecare.spring.rest.dto.AppointmentDTO;
import com.hexaware.amazecare.spring.rest.dto.ConsultationDTO;
import com.hexaware.amazecare.spring.rest.dto.DoctorDTO;
import com.hexaware.amazecare.spring.rest.dto.MedicalRecordDTO;
import com.hexaware.amazecare.spring.rest.dto.PatientDTO;
import com.hexaware.amazecare.spring.rest.entity.Appointment;
import com.hexaware.amazecare.spring.rest.entity.Consultation;
import com.hexaware.amazecare.spring.rest.entity.Doctor;
import com.hexaware.amazecare.spring.rest.entity.MedicalRecord;
import com.hexaware.amazecare.spring.rest.entity.Patient;

@SpringBootTest
@Transactional
class MedicalRecordServiceTest {

    @Autowired
    private MedicalRecordService medicalRecordService;

    @Autowired
    private PatientService patientService;

    @Autowired
    private DoctorService doctorService;

    @Autowired
    private AppointmentService appointmentService;

    @Autowired
    private ConsultationService consultationService;

    @Autowired
    private MedicalRecordDTO medicalRecordDto;

    @Autowired
    private ConsultationDTO consultationDto;

    @Autowired
    private AppointmentDTO appointmentDto;

    @Autowired
    private PatientDTO patientDto;

    @Autowired
    private DoctorDTO doctorDto;

    private Integer patientId;
    private Integer doctorId;
    private Integer appointmentId;
    private Integer consultationId;
    private Integer recordId;

    @BeforeAll
    static void setUpBeforeClass() throws Exception {

    }

    @BeforeEach
    void setUp() {

        patientDto.setFullName("Arthur Dent");
        patientDto.setEmail("arthur.dent@galaxy.com");
        patientDto.setMobileNumber("9988776655");
        patientDto.setDateOfBirth(LocalDate.of(1980, 5, 25));
        patientDto.setGender("Male");
        patientDto.setCreatedAt(LocalDateTime.now());

        Patient patient = patientService.signUp(patientDto);
        patientId = patient.getPatientId();

        doctorDto.setFullName("Dr. Leonard McCoy");
        doctorDto.setEmail("mccoy.enterprise@starfleet.com");
        doctorDto.setSpecialty("Space Medicine");
        doctorDto.setQualification("MD");
        doctorDto.setDesignation("Chief Medical Officer");
        doctorDto.setExperienceYears(15);
        doctorDto.setCreatedAt(LocalDateTime.now());

        Doctor doctor = doctorService.registerDoctor(doctorDto);
        doctorId = doctor.getDoctorId();

        appointmentDto.setPatientId(patientId);
        appointmentDto.setDoctorId(doctorId);
        appointmentDto.setAppointmentDate(LocalDateTime.now().plusDays(1));
        appointmentDto.setVisitType("General Checkup");
        appointmentDto.setSymptomsDescription("Persistent travel headaches");
        appointmentDto.setStatus("PENDING");

        Appointment appointment = appointmentService.scheduleAppointment(appointmentDto);
        appointmentId = appointment.getAppointmentId();

        consultationDto.setAppointmentId(appointmentId);
        consultationDto.setCurrentSymptoms("Severe migrating migraine");
        consultationDto.setPhysicalExamination("BP normal, pupils reactive");
        consultationDto.setTreatmentPlan("Rest for 48 hours and fluids");
        consultationDto.setDiagnosis("Stress Exhaustion");
        consultationDto.setRecommendedTests("None");
        consultationDto.setConsultationDate(LocalDateTime.now());

        Consultation consultation = consultationService.saveConsultation(consultationDto);
        consultationId = consultation.getConsultationId();

        medicalRecordDto.setPatientId(patientId);
        medicalRecordDto.setDoctorId(doctorId);
        medicalRecordDto.setConsultationId(consultationId);
        medicalRecordDto.setRecordDate(LocalDateTime.now());

        MedicalRecord medicalRecord = medicalRecordService.logMedicalRecord(medicalRecordDto);
        recordId = medicalRecord.getRecordId();
    }

    @Test
    void testLogMedicalRecord() {

        MedicalRecordDTO record = medicalRecordService.getRecordById(recordId);

        assertNotNull(record);
        
        assertEquals(patientId, record.getPatientId());
        assertEquals(doctorId, record.getDoctorId());
        assertEquals(consultationId, record.getConsultationId());
    }

    @Test
    void testUpdateMedicalRecord() {

        LocalDateTime newRecordDate = LocalDateTime.now().minusDays(2);
        MedicalRecord updatedRecord = medicalRecordService.updateMedicalRecord(recordId, newRecordDate);

        assertNotNull(updatedRecord);
        assertEquals(recordId, updatedRecord.getRecordId());
        assertEquals(newRecordDate, updatedRecord.getRecordDate());
    }

    @Test
    void testGetRecordById() {

        MedicalRecordDTO resultDto = null;

        try {
            resultDto = medicalRecordService.getRecordById(recordId);
        } catch (Exception e) {
            e.printStackTrace();
        }

        assertNotNull(resultDto);
        
        assertEquals(patientId, resultDto.getPatientId());
        assertEquals(doctorId, resultDto.getDoctorId());
    }

    @Test
    void testGetRecordsByPatient() {

        List<MedicalRecord> patientRecords = null;

        try {
            patientRecords = medicalRecordService.getRecordsByPatient(patientId);
        } catch (Exception e) {
            e.printStackTrace();
        }

        assertNotNull(patientRecords);
        assertTrue(patientRecords.size() > 0);
        assertEquals(patientId, patientRecords.get(0).getPatient().getPatientId());
    }

    @Test
    void testGetRecordsByDoctor() {

        List<MedicalRecord> doctorRecords = null;

        try {
            doctorRecords = medicalRecordService.getRecordsByDoctor(doctorId);
        } catch (Exception e) {
            e.printStackTrace();
        }

        assertNotNull(doctorRecords);
        assertTrue(doctorRecords.size() > 0);
        assertEquals(doctorId, doctorRecords.get(0).getDoctor().getDoctorId());
    }

    @Test
    void testGetAllMedicalRecords() {

        List<MedicalRecord> list = null;

        try {
            list = medicalRecordService.getAllMedicalRecords();
        } catch (Exception e) {
            e.printStackTrace();
        }

        assertNotNull(list);
        assertTrue(list.size() > 0);
    }

    @Test
    void testDeleteMedicalRecord() {

        medicalRecordService.deleteMedicalRecord(recordId);

        try {
            medicalRecordService.getRecordById(recordId);
            fail("Should have thrown RuntimeException because the medical record ID was deleted.");
        } catch (RuntimeException e) {
            assertEquals("Medical record fetch failed! Record not found for ID: " + recordId, e.getMessage());
        }
    }
}