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
import com.hexaware.amazecare.spring.rest.dto.MedicineDTO;
import com.hexaware.amazecare.spring.rest.dto.PatientDTO;
import com.hexaware.amazecare.spring.rest.dto.PrescriptionDTO;
import com.hexaware.amazecare.spring.rest.entity.Appointment;
import com.hexaware.amazecare.spring.rest.entity.Consultation;
import com.hexaware.amazecare.spring.rest.entity.Doctor;
import com.hexaware.amazecare.spring.rest.entity.Medicine;
import com.hexaware.amazecare.spring.rest.entity.Patient;
import com.hexaware.amazecare.spring.rest.entity.Prescription;

@SpringBootTest
@Transactional
class PrescriptionServiceTest {

    @Autowired
    private PrescriptionService prescriptionService;

    @Autowired
    private PatientService patientService;

    @Autowired
    private DoctorService doctorService;

    @Autowired
    private AppointmentService appointmentService;

    @Autowired
    private ConsultationService consultationService;

    @Autowired
    private MedicineService medicineService;

    @Autowired
    private PrescriptionDTO prescriptionDto;

    @Autowired
    private ConsultationDTO consultationDto;

    @Autowired
    private AppointmentDTO appointmentDto;

    @Autowired
    private PatientDTO patientDto;

    @Autowired
    private DoctorDTO doctorDto;

    @Autowired
    private MedicineDTO medicineDto;

    private Integer patientId;
    private Integer doctorId;
    private Integer appointmentId;
    private Integer consultationId;
    private Integer medicineId;
    private Integer prescriptionId;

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

        medicineDto.setName("Paracetamol");
        medicineDto.setActive(true);

        Medicine medicine = medicineService.addMedicine(medicineDto);
        medicineId = medicine.getMedicineId();

        prescriptionDto.setConsultationId(consultationId);
        prescriptionDto.setMedicineId(medicineId);
        prescriptionDto.setDosage("500mg");
        prescriptionDto.setFrequency("Twice a day");
        prescriptionDto.setTiming("After meals");
        prescriptionDto.setDurationDays(5);

        Prescription prescription = prescriptionService.addPrescription(prescriptionDto);
        prescriptionId = prescription.getPrescriptionId();
    }

    @Test
    void testAddPrescription() {

        PrescriptionDTO resultDto = null;

        try {
            resultDto = prescriptionService.getRecordById(prescriptionId);
        } catch (Exception e) {
            e.printStackTrace();
        }

        assertNotNull(resultDto);
        
        assertEquals("500mg", resultDto.getDosage());
    }

    @Test
    void testUpdatePrescription() {

        
        prescriptionDto.setConsultationId(consultationId);
        prescriptionDto.setMedicineId(medicineId);
        prescriptionDto.setDosage("650mg");
        prescriptionDto.setFrequency("Thrice a day");
        prescriptionDto.setTiming("Before meals");
        prescriptionDto.setDurationDays(7);

        Prescription updated = prescriptionService.updatePrescription(prescriptionDto);

        assertNotNull(updated);
        assertEquals("650mg", updated.getDosage());
        assertEquals("Thrice a day", updated.getFrequency());
        assertEquals(7, updated.getDurationDays());
    }

    @Test
    void testGetRecordById() {

        PrescriptionDTO resultDto = null;

        try {
            resultDto = prescriptionService.getRecordById(prescriptionId);
        } catch (Exception e) {
            e.printStackTrace();
        }

        assertNotNull(resultDto);
        
        assertEquals(consultationId, resultDto.getConsultationId());
        assertEquals(medicineId, resultDto.getMedicineId());
    }

    @Test
    void testGetByConsultation() {

        List<Prescription> list = null;

        try {
            list = prescriptionService.getByConsultation(consultationId);
        } catch (Exception e) {
            e.printStackTrace();
        }

        assertNotNull(list);
        assertTrue(list.size() > 0);
        assertEquals(consultationId, list.get(0).getConsultation().getConsultationId());
    }

    @Test
    void testGetMedicineByPrescription() {

        List<Prescription> list = null;

        try {
            list = prescriptionService.getMedicineByPrescription(medicineId);
        } catch (Exception e) {
            e.printStackTrace();
        }

        assertNotNull(list);
        assertTrue(list.size() > 0);
        assertEquals(medicineId, list.get(0).getMedicine().getMedicineId());
    }

    @Test
    void testDeletePrescription() {

        prescriptionService.deletePrescription("500mg");

        try {
            prescriptionService.getRecordById(prescriptionId);
            fail("Should have thrown RuntimeException because the prescription was deleted.");
        } catch (RuntimeException e) {
            assertEquals(
                    "Prescription record fetch failed! ID not found: " + prescriptionId,
                    e.getMessage());
        }
    }
}