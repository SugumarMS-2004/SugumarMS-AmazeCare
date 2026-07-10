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
import com.hexaware.amazecare.spring.rest.dto.PatientDTO;
import com.hexaware.amazecare.spring.rest.entity.Appointment;
import com.hexaware.amazecare.spring.rest.entity.Consultation;
import com.hexaware.amazecare.spring.rest.entity.Doctor;
import com.hexaware.amazecare.spring.rest.entity.Patient;

@SpringBootTest
@Transactional
class ConsultationServiceTest {

    @Autowired
    private ConsultationService consultationService;

    @Autowired
    private PatientService patientService;

    @Autowired
    private DoctorService doctorService;

    @Autowired
    private AppointmentService appointmentService;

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
    }

    @Test
    void testSaveConsultation() {

        List<Consultation> list = consultationService.getAllConsultations();

        assertNotNull(list);
        assertTrue(list.size() > 0);

        Consultation baseConsultation = list.stream()
        		.filter(c -> c.getConsultationId() == consultationId)
                .findFirst()
                .orElse(null);

        assertNotNull(baseConsultation);
        assertEquals("Stress Exhaustion", baseConsultation.getDiagnosis());
        assertEquals(appointmentId, baseConsultation.getAppointment().getAppointmentId());
    }

    @Test
    void testUpdateConsultation() {

        LocalDateTime newDate = LocalDateTime.now().plusHours(2);

        Consultation updated = consultationService.updateConsultation(consultationId, newDate);

        assertNotNull(updated);
        assertEquals(consultationId, updated.getConsultationId());
        assertEquals(newDate, updated.getConsultationDate());
    }

    @Test
    void testGetConsultationByAppointment() {

        ConsultationDTO resultDto = consultationService.getConsultationByAppointment(appointmentId);

        assertNotNull(resultDto);
        assertEquals("Stress Exhaustion", resultDto.getDiagnosis());
        assertEquals(appointmentId, resultDto.getAppointmentId());
    }

    @Test
    void testGetConsultationsByDiagnosis() {

        List<Consultation> list = consultationService.getConsultationsByDiagnosis("Stress Exhaustion");

        assertNotNull(list);
        assertTrue(list.size() > 0);
        assertEquals("Stress Exhaustion", list.get(0).getDiagnosis());
    }

    @Test
    void testGetAllConsultations() {

        List<Consultation> list = consultationService.getAllConsultations();

        assertNotNull(list);
        assertTrue(list.size() > 0);
    }

    @Test
    void testDeleteConsultation() {

        consultationService.deleteConsultation(consultationId);

        try {
            consultationService.getConsultationByAppointment(appointmentId);
            fail("Should have thrown RuntimeException because the consultation record was deleted.");
        } catch (RuntimeException e) {
            assertEquals(
                    "Consultation record not found for Appointment ID: " + appointmentId,
                    e.getMessage());
        }
    }
}