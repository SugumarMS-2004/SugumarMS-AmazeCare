package com.hexaware.amazecare.spring.rest.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import java.time.LocalDateTime;
import java.util.List;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import com.hexaware.amazecare.spring.rest.dto.DoctorDTO;
import com.hexaware.amazecare.spring.rest.entity.Doctor;

@SpringBootTest
@Transactional
class DoctorServiceTest {

    @Autowired
    private DoctorService doctorService;

    @Autowired
    private DoctorDTO doctorDto;

    private Integer doctorId;

    @BeforeAll
    static void setUpBeforeClass() throws Exception {

    }

    @BeforeEach
    void setUp() {

        doctorDto.setFullName("Dr. Leonard McCoy");
        doctorDto.setEmail("mccoy.enterprise@starfleet.com");
        doctorDto.setSpecialty("Space Medicine");
        doctorDto.setQualification("MD");
        doctorDto.setDesignation("Chief Medical Officer");
        doctorDto.setExperienceYears(15);
        doctorDto.setCreatedAt(LocalDateTime.now());

        Doctor doctor = doctorService.registerDoctor(doctorDto);
        doctorId = doctor.getDoctorId();
    }

    @Test
    void testRegisterDoctor() {

        DoctorDTO doctor = doctorService.getDoctorProfile(doctorId);

        assertNotNull(doctor);
        assertEquals("Dr. Leonard McCoy", doctor.getFullName());
        assertEquals("mccoy.enterprise@starfleet.com", doctor.getEmail());
    }

    @Test
    void testUpdateDoctor() {

        
        doctorDto.setFullName("Dr. Leonard McCoy Sr.");
        doctorDto.setEmail("mccoy.updated@starfleet.com");
        doctorDto.setSpecialty("Advanced Space Medicine");
        doctorDto.setQualification("MD PhD");
        doctorDto.setDesignation("Surgeon General");
        doctorDto.setExperienceYears(18);

        Doctor updatedDoctor = doctorService.updateDoctor(doctorDto);

        assertNotNull(updatedDoctor);
        assertEquals("Dr. Leonard McCoy Sr.", updatedDoctor.getFullName());
        assertEquals("mccoy.updated@starfleet.com", updatedDoctor.getEmail());
        assertEquals(18, updatedDoctor.getExperienceYears());
    }

    @Test
    void testGetDoctorProfile() {

        DoctorDTO profileDto = null;

        try {
            profileDto = doctorService.getDoctorProfile(doctorId);
        } catch (Exception e) {
            e.printStackTrace();
        }

        assertNotNull(profileDto);
        
        assertEquals("Dr. Leonard McCoy", profileDto.getFullName());
        assertEquals("Space Medicine", profileDto.getSpecialty());
    }

    @Test
    void testGetDoctorsBySpecialty() {

        List<Doctor> list = null;

        try {
            list = doctorService.getDoctorsBySpecialty("Space Medicine");
        } catch (Exception e) {
            e.printStackTrace();
        }

        assertNotNull(list);
        assertTrue(list.size() > 0);
        assertEquals("Space Medicine", list.get(0).getSpecialty());
    }

    @Test
    void testGetAllActiveDoctors() {

        List<Doctor> list = null;

        try {
            list = doctorService.getAllActiveDoctors();
        } catch (Exception e) {
            e.printStackTrace();
        }

        assertNotNull(list);
        assertTrue(list.size() > 0);
    }

    @Test
    void testDeleteDoctor() {

        doctorService.deleteDoctor(doctorId);

        try {
            doctorService.getDoctorProfile(doctorId);
            fail("Should have thrown RuntimeException because the doctor ID was deleted.");
        } catch (RuntimeException e) {
            assertEquals(
                    "Doctor profile fetch failed! Record not found for ID: " + doctorId,
                    e.getMessage());
        }
    }
}