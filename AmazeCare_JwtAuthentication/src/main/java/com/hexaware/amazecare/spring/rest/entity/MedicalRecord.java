package com.hexaware.amazecare.spring.rest.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "medical_records")
public class MedicalRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "record_id")
    private int recordId;

   

    @Column(name = "record_date")
    private LocalDateTime recordDate;
    
    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "patient_id", nullable = false)
    private Patient patient;

    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "doctor_id", nullable = false)
    private Doctor doctor;

    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "consultation_id", nullable = false)
    private Consultation consultation;

    public MedicalRecord() {}
    
    

    public MedicalRecord(int recordId, LocalDateTime recordDate, Patient patient, Doctor doctor,
			Consultation consultation) {
		super();
		this.recordId = recordId;
		this.recordDate = recordDate;
		this.patient = patient;
		this.doctor = doctor;
		this.consultation = consultation;
	}



	public int getRecordId() {
		return recordId;
	}



	public void setRecordId(int recordId) {
		this.recordId = recordId;
	}



	public LocalDateTime getRecordDate() {
		return recordDate;
	}



	public void setRecordDate(LocalDateTime recordDate) {
		this.recordDate = recordDate;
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



	public Consultation getConsultation() {
		return consultation;
	}



	public void setConsultation(Consultation consultation) {
		this.consultation = consultation;
	}



	
    
}