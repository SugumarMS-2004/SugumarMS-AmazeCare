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

import com.hexaware.amazecare.spring.rest.dto.PatientDTO;
import com.hexaware.amazecare.spring.rest.entity.Patient;

@SpringBootTest
@Transactional
class PatientServiceTest {

    @Autowired
    private PatientService patientService;

    @Autowired
    private PatientDTO patientDto;

    private Integer patientId;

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
    }

    @Test
    void testSignUp() {

        PatientDTO patient = patientService.getPatientProfile(patientId);

        assertNotNull(patient);
        
        assertEquals("Arthur Dent", patient.getFullName());
        assertEquals("arthur.dent@galaxy.com", patient.getEmail());
    }

    @Test
    void testUpdatePatientProfile() {

        
        patientDto.setFullName("Arthur Prefect");
        patientDto.setEmail("prefect.a@galaxy.com");
        patientDto.setMobileNumber("9988776655");
        patientDto.setDateOfBirth(LocalDate.of(1980, 5, 25));
        patientDto.setGender("Male");
        patientDto.setCreatedAt(LocalDateTime.now());

        Patient updated = patientService.updatePatientProfile(patientDto);

        assertNotNull(updated);
        assertEquals("Arthur Prefect", updated.getFullName());
        assertEquals("prefect.a@galaxy.com", updated.getEmail());
    }

    @Test
    void testGetPatientProfile() {

        PatientDTO profileDto = null;

        try {
            profileDto = patientService.getPatientProfile(patientId);
        } catch (Exception e) {
            e.printStackTrace();
        }

        assertNotNull(profileDto);
       
        assertEquals("Arthur Dent", profileDto.getFullName());
    }

    @Test
    void testGetAllPatients() {

        List<Patient> list = null;

        try {
            list = patientService.getAllPatients();
        } catch (Exception e) {
            e.printStackTrace();
        }

        assertNotNull(list);
        assertTrue(list.size() > 0);
    }

    @Test
    void testDeletePatientProfile() {

        patientService.deletePatientProfile("Arthur Dent");

        try {
            patientService.getPatientProfile(patientId);
            fail("Should have thrown RuntimeException because the patient profile was deleted.");
        } catch (RuntimeException e) {
            assertEquals(
                    "Patient record fetch failed! Profile not found for ID: " + patientId,
                    e.getMessage());
        }
    }
}