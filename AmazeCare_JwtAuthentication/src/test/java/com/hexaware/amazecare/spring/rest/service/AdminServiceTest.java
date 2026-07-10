package com.hexaware.amazecare.spring.rest.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import com.hexaware.amazecare.spring.rest.dto.AppointmentDTO;
import com.hexaware.amazecare.spring.rest.dto.DoctorDTO;
import com.hexaware.amazecare.spring.rest.dto.PatientDTO;
import com.hexaware.amazecare.spring.rest.entity.Appointment;
import com.hexaware.amazecare.spring.rest.entity.Doctor;
import com.hexaware.amazecare.spring.rest.entity.Patient;

@SpringBootTest
@Transactional
class AdminServiceTest {

    @Autowired
    private AdminService adminService;

    @Autowired
    private DoctorDTO doctorDto;

    @Autowired
    private PatientDTO patientDto;

    @Autowired
    private AppointmentDTO appointmentDto;

    @BeforeAll
    static void setUpBeforeClass() throws Exception {
    }

    @Test
    void testAddDoctor() {

       
        doctorDto.setFullName("Dr. Robert Liston");
        doctorDto.setEmail("robert.liston@amazecare.com");
        doctorDto.setSpecialty("General Surgery");
        doctorDto.setQualification("MBBS, MS");
        doctorDto.setDesignation("Senior Surgeon");
        doctorDto.setExperienceYears(12);
        doctorDto.setCreatedAt(LocalDateTime.now());

        Doctor savedDoctor = adminService.addDoctor(doctorDto);

        assertNotNull(savedDoctor);
        assertNotNull(savedDoctor.getDoctorId()); // Auto-generated
        assertEquals("Dr. Robert Liston", savedDoctor.getFullName());
    }

    @Test
    void testGetAllDoctors() {

        List<Doctor> list = adminService.getAllDoctors();

        assertNotNull(list);
        assertTrue(list.size() >= 0);
    }

    @Test
    void testAddPatient() {


        patientDto.setFullName("John Doe");
        patientDto.setEmail("john.doe@example.com");
        patientDto.setMobileNumber("9876543210");
        patientDto.setDateOfBirth(LocalDate.of(1995, 8, 15));
        patientDto.setGender("Male");
        patientDto.setCreatedAt(LocalDateTime.now());

        Patient savedPatient = adminService.addPatient(patientDto);

        assertNotNull(savedPatient);
        assertNotNull(savedPatient.getPatientId()); // Auto-generated
        assertEquals("John Doe", savedPatient.getFullName());
    }

    @Test
    void testDeletePatient() {


        patientDto.setFullName("Jane Doe");
        patientDto.setEmail("jane.doe@example.com");
        patientDto.setMobileNumber("9876543211");
        patientDto.setDateOfBirth(LocalDate.of(1996, 3, 10));
        patientDto.setGender("Female");
        patientDto.setCreatedAt(LocalDateTime.now());

        Patient savedPatient = adminService.addPatient(patientDto);

        Integer patientId = savedPatient.getPatientId();

        adminService.deletePatient(patientId);

        assertThrows(RuntimeException.class, () -> {
            adminService.getPatientById(patientId);
        });
    }

    @Test
    void testAddAppointment() {

        
        doctorDto.setFullName("Dr. Sarah Jenkins");
        doctorDto.setEmail("sarah.j@amazecare.com");
        doctorDto.setSpecialty("Pediatrics");
        doctorDto.setQualification("MD");
        doctorDto.setDesignation("Specialist");
        doctorDto.setExperienceYears(6);
        doctorDto.setCreatedAt(LocalDateTime.now());

        Doctor doctor = adminService.addDoctor(doctorDto);

     
        patientDto.setFullName("Alice Smith");
        patientDto.setEmail("alice.s@example.com");
        patientDto.setMobileNumber("9123456789");
        patientDto.setDateOfBirth(LocalDate.of(2010, 4, 20));
        patientDto.setGender("Female");
        patientDto.setCreatedAt(LocalDateTime.now());

        Patient patient = adminService.addPatient(patientDto);

     
        appointmentDto.setDoctorId(doctor.getDoctorId());
        appointmentDto.setPatientId(patient.getPatientId());
        appointmentDto.setAppointmentDate(LocalDateTime.now().plusDays(2));
        appointmentDto.setVisitType("Consultation");
        appointmentDto.setSymptomsDescription("Fever and cold");
        appointmentDto.setStatus("PENDING");

        Appointment savedAppointment = adminService.addAppointment(appointmentDto);

        assertNotNull(savedAppointment);
        assertNotNull(savedAppointment.getAppointmentId()); // Auto-generated
        assertEquals(patient.getPatientId(), savedAppointment.getPatient().getPatientId());
        assertEquals(doctor.getDoctorId(), savedAppointment.getDoctor().getDoctorId());
    }

    @Test
    void testGetAppointmentById() {

        assertThrows(RuntimeException.class, () -> {
            adminService.getAppointmentById(9999);
        });
    }

    @Test
    void testGetAllAppointments() {

        List<Appointment> list = adminService.getAllAppointments();

        assertNotNull(list);
        assertTrue(list.size() >= 0);
    }

    @Test
    void testGetReportSummary() {

        List<Object[]> summary = adminService.getReportSummary();

        assertNotNull(summary);
        assertTrue(summary.size() >= 0);
    }
}