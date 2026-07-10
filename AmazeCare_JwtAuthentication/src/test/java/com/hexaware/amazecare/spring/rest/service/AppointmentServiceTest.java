package com.hexaware.amazecare.spring.rest.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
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
class AppointmentServiceTest {

    @Autowired
    private AppointmentService appointmentService;

    @Autowired
    private PatientService patientService;

    @Autowired
    private DoctorService doctorService;

    private AppointmentDTO appointmentDto;
    private PatientDTO patientDto;
    private DoctorDTO doctorDto;

    private Integer patientId;
    private Integer doctorId;
    private Integer appointmentId;

    @BeforeEach
    void setUp() {

        patientDto = new PatientDTO();
        doctorDto = new DoctorDTO();
        appointmentDto = new AppointmentDTO();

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
    }

    @Test
    void testScheduleAppointment() {

        AppointmentDTO newAppointment = new AppointmentDTO();

        newAppointment.setPatientId(patientId);
        newAppointment.setDoctorId(doctorId);
        newAppointment.setAppointmentDate(LocalDateTime.now().plusDays(2));
        newAppointment.setVisitType("Follow-up");
        newAppointment.setSymptomsDescription("Improved condition");
        newAppointment.setStatus("CONFIRMED");

        Appointment scheduledAppt = appointmentService.scheduleAppointment(newAppointment);

        assertNotNull(scheduledAppt);
        assertNotNull(scheduledAppt.getAppointmentId());
        assertEquals("CONFIRMED", scheduledAppt.getStatus());
        assertEquals(patientId, scheduledAppt.getPatient().getPatientId());
        assertEquals(doctorId, scheduledAppt.getDoctor().getDoctorId());
    }

    @Test
    void testUpdateAppointmentStatus() {

        Appointment updatedAppt = appointmentService.updateAppointmentStatus(appointmentId, "COMPLETED");

        assertNotNull(updatedAppt);
        assertEquals(appointmentId, updatedAppt.getAppointmentId());
        assertEquals("COMPLETED", updatedAppt.getStatus());
    }

    

    @Test
    void testGetAllAppointments() {

        List<Appointment> list = appointmentService.getAllAppointments();

        assertNotNull(list);
        assertFalse(list.isEmpty());
    }

    @Test
    void testDeleteAppointment() {

        appointmentService.deleteAppointment(appointmentId);

        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> appointmentService.updateAppointmentStatus(
                        appointmentId, "CANCELLED")
        );

        assertEquals(
                "Appointment record not found for ID: " + appointmentId,
                exception.getMessage()
        );
    }
}