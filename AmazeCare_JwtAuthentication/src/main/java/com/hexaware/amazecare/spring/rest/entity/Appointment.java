package com.hexaware.amazecare.spring.rest.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "appointments")
public class Appointment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "appointment_id")
    private int appointmentId;

    @Column(name = "appointment_date")
    private LocalDateTime appointmentDate;

    @Column(name = "visit_type", length = 50)
    private String visitType;

    @Column(name = "symptoms_description", columnDefinition = "TEXT")
    private String symptomsDescription;

    @Column(name = "status", length = 50)
    private String status;
    
    @JsonIgnore
    @OneToOne(mappedBy = "appointment", cascade = CascadeType.ALL)
    private Consultation consultation;
    
   @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "patient_id", nullable = false)
    private Patient patient;
    
    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "doctor_id", nullable = false)
    private Doctor doctor;

    public Appointment() {}
    
    public Appointment(int appointmentId, LocalDateTime appointmentDate, String visitType, String symptomsDescription,
			String status, Consultation consultation, Patient patient, Doctor doctor) {
		super();
		this.appointmentId = appointmentId;
		this.appointmentDate = appointmentDate;
		this.visitType = visitType;
		this.symptomsDescription = symptomsDescription;
		this.status = status;
		this.consultation = consultation;
		this.patient = patient;
		this.doctor = doctor;
	}

	public int getAppointmentId() {
		return appointmentId;
	}

	public void setAppointmentId(int appointmentId) {
		this.appointmentId = appointmentId;
	}

	public LocalDateTime getAppointmentDate() {
		return appointmentDate;
	}

	public void setAppointmentDate(LocalDateTime appointmentDate) {
		this.appointmentDate = appointmentDate;
	}

	public String getVisitType() {
		return visitType;
	}

	public void setVisitType(String visitType) {
		this.visitType = visitType;
	}

	public String getSymptomsDescription() {
		return symptomsDescription;
	}

	public void setSymptomsDescription(String symptomsDescription) {
		this.symptomsDescription = symptomsDescription;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Consultation getConsultation() {
		return consultation;
	}

	public void setConsultation(Consultation consultation) {
		this.consultation = consultation;
	}

	public Patient getPatient() {
		return patient;
	}

	public void setPatient(Patient patient) {
		this.patient = patient;
	}

	public Doctor getDoctor() {
		return doctor;
	}

	public void setDoctor(Doctor doctor) {
		this.doctor = doctor;
	}
}