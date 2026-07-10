package com.hexaware.amazecare.spring.rest.dto;

import java.time.LocalDateTime;
import jakarta.validation.constraints.*;
import org.springframework.stereotype.Component;

@Component
public class MedicalRecordDTO {

	

    @Min(value = 1)
    private int patientId;       

    @Min(value = 1)
    private int doctorId;        

    @Min(value = 1)
    private int consultationId;  

   
    @PastOrPresent(message = "Record date cannot be in the future")
    private LocalDateTime recordDate;
    
    public MedicalRecordDTO() {}

	public MedicalRecordDTO( @Min(1) int patientId, @Min(1) int doctorId, @Min(1) int consultationId,
			@NotNull(message = "Record date must not be null") @PastOrPresent(message = "Record date cannot be in the future") LocalDateTime recordDate) {
		super();
		
		this.patientId = patientId;
		this.doctorId = doctorId;
		this.consultationId = consultationId;
		this.recordDate = recordDate;
	}

	
	public int getPatientId() {
		return patientId;
	}

	public void setPatientId(int patientId) {
		this.patientId = patientId;
	}

	public int getDoctorId() {
		return doctorId;
	}

	public void setDoctorId(int doctorId) {
		this.doctorId = doctorId;
	}

	public int getConsultationId() {
		return consultationId;
	}

	public void setConsultationId(int consultationId) {
		this.consultationId = consultationId;
	}

	public LocalDateTime getRecordDate() {
		return recordDate;
	}

	public void setRecordDate(LocalDateTime recordDate) {
		this.recordDate = recordDate;
	}

    
}