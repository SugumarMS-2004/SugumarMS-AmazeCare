package com.hexaware.amazecare.spring.rest.dto;

import java.time.LocalDateTime;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import org.springframework.stereotype.Component;

@Component
public class AppointmentDTO {
     
	
	
    @Min(value = 1)
    private int patientId;   

    @Min(value = 1)
    private int doctorId;    

    @NotNull(message = "Appointment date must not be null")
    @FutureOrPresent(message = "Appointment date must be in the present or future")
    private LocalDateTime appointmentDate;

    @NotBlank(message = "Visit type must not be empty")
    @Pattern(regexp = "^[A-Za-z ]+$")
    private String visitType;

    @NotBlank(message = "Symptoms description must not be empty")
    @Pattern(regexp = "^[A-Za-z0-9 ,.-]+$")
    private String symptomsDescription;

    @NotBlank(message = "Status must not be empty")
    @Pattern(regexp = "^[A-Za-z]+$")
    private String status;

    
    public AppointmentDTO() {}


	public AppointmentDTO( @Min(1) int patientId, @Min(1) int doctorId,
			@NotNull(message = "Appointment date must not be null") @FutureOrPresent(message = "Appointment date must be in the present or future") LocalDateTime appointmentDate,
			@NotBlank(message = "Visit type must not be empty") @Pattern(regexp = "^[A-Za-z ]+$") String visitType,
			@NotBlank(message = "Symptoms description must not be empty") @Pattern(regexp = "^[A-Za-z0-9 ,.-]+$") String symptomsDescription,
			@NotBlank(message = "Status must not be empty") @Pattern(regexp = "^[A-Za-z]+$") String status) {
		super();
	
		this.patientId = patientId;
		this.doctorId = doctorId;
		this.appointmentDate = appointmentDate;
		this.visitType = visitType;
		this.symptomsDescription = symptomsDescription;
		this.status = status;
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

   
}