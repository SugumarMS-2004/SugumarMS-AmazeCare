package com.hexaware.amazecare.spring.rest.dto;

import java.time.LocalDateTime;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Pattern;
import org.springframework.stereotype.Component;

@Component
public class ConsultationDTO {

	
	
    @Min(value = 1)
    private int appointmentId; 

    @NotBlank(message = "Current symptoms must not be empty")
    @Pattern(regexp = "^[A-Za-z0-9 ,.-]+$")
    private String currentSymptoms;

    @NotBlank(message = "Physical examination records must not be empty")
    private String physicalExamination;

    @NotBlank(message = "Treatment plan must not be empty")
    @Pattern(regexp = "^[A-Za-z0-9 ,.-]+$")
    private String treatmentPlan;

   


	@NotBlank(message = "Diagnosis must not be empty")
    private String diagnosis;

    
    @Pattern(regexp = "^[A-Za-z0-9 ,.-]*$")
    private String recommendedTests;

 
    @PastOrPresent(message = "Consultation date cannot be in the future")
    private LocalDateTime consultationDate;

    
    public ConsultationDTO() {}


	public ConsultationDTO( @Min(1) int appointmentId,
			@NotBlank(message = "Current symptoms must not be empty") @Pattern(regexp = "^[A-Za-z0-9 ,.-]+$") String currentSymptoms,
			@NotBlank(message = "Physical examination records must not be empty") @Pattern(regexp = "^[A-Za-z0-9 ,.-]+$") String physicalExamination,
			@NotBlank(message = "Treatment plan must not be empty") @Pattern(regexp = "^[A-Za-z0-9 ,.-]+$") String treatmentPlan,
			@NotBlank(message = "Diagnosis must not be empty") @Pattern(regexp = "^[A-Za-z0-9 ,.-]+$") String diagnosis,
			@Pattern(regexp = "^[A-Za-z0-9 ,.-]*$") String recommendedTests,
			@NotNull(message = "Consultation date must not be null") @PastOrPresent(message = "Consultation date cannot be in the future") LocalDateTime consultationDate) {
		super();
		
		this.appointmentId = appointmentId;
		this.currentSymptoms = currentSymptoms;
		this.physicalExamination = physicalExamination;
		this.treatmentPlan = treatmentPlan;
		this.diagnosis = diagnosis;
		this.recommendedTests = recommendedTests;
		this.consultationDate = consultationDate;
	}


	 


	public int getAppointmentId() {
		return appointmentId;
	}


	public void setAppointmentId(int appointmentId) {
		this.appointmentId = appointmentId;
	}


	public String getCurrentSymptoms() {
		return currentSymptoms;
	}


	public void setCurrentSymptoms(String currentSymptoms) {
		this.currentSymptoms = currentSymptoms;
	}


	public String getPhysicalExamination() {
		return physicalExamination;
	}


	public void setPhysicalExamination(String physicalExamination) {
		this.physicalExamination = physicalExamination;
	}


	public String getTreatmentPlan() {
		return treatmentPlan;
	}


	public void setTreatmentPlan(String treatmentPlan) {
		this.treatmentPlan = treatmentPlan;
	}


	public String getDiagnosis() {
		return diagnosis;
	}


	public void setDiagnosis(String diagnosis) {
		this.diagnosis = diagnosis;
	}


	public String getRecommendedTests() {
		return recommendedTests;
	}


	public void setRecommendedTests(String recommendedTests) {
		this.recommendedTests = recommendedTests;
	}


	public LocalDateTime getConsultationDate() {
		return consultationDate;
	}


	public void setConsultationDate(LocalDateTime consultationDate) {
		this.consultationDate = consultationDate;
	}

    
}