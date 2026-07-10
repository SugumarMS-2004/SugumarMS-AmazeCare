package com.hexaware.amazecare.spring.rest.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "consultations")
public class Consultation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "consultation_id")
    private int consultationId;


    @Column(name = "current_symptoms", columnDefinition = "TEXT")
    private String currentSymptoms;

    @Column(name = "physical_examination", columnDefinition = "TEXT")
    private String physicalExamination;

    @Column(name = "treatment_plan", columnDefinition = "TEXT")
    private String treatmentPlan;

    @Column(name = "diagnosis", columnDefinition = "TEXT")
    private String diagnosis;

    @Column(name = "recommended_tests", columnDefinition = "TEXT")
    private String recommendedTests;

    @Column(name = "consultation_date")
    private LocalDateTime consultationDate;

    @JsonIgnore
    @OneToMany(mappedBy = "consultation", cascade = CascadeType.ALL)
    private List<Prescription> prescriptions;
    

    @JsonIgnore
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "appointment_id", unique = true, nullable = false)
    private Appointment appointment;
    
    
    public Consultation() {}
    
    
    

    public Consultation(int consultationId, String currentSymptoms, String physicalExamination, String treatmentPlan,
			String diagnosis, String recommendedTests, LocalDateTime consultationDate, List<Prescription> prescriptions,
			Appointment appointment) {
		super();
		this.consultationId = consultationId;
		this.currentSymptoms = currentSymptoms;
		this.physicalExamination = physicalExamination;
		this.treatmentPlan = treatmentPlan;
		this.diagnosis = diagnosis;
		this.recommendedTests = recommendedTests;
		this.consultationDate = consultationDate;
		this.prescriptions = prescriptions;
		this.appointment = appointment;
	}




	public int getConsultationId() {
		return consultationId;
	}




	public void setConsultationId(int consultationId) {
		this.consultationId = consultationId;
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




	public List<Prescription> getPrescriptions() {
		return prescriptions;
	}




	public void setPrescriptions(List<Prescription> prescriptions) {
		this.prescriptions = prescriptions;
	}




	public Appointment getAppointment() {
		return appointment;
	}




	public void setAppointment(Appointment appointment) {
		this.appointment = appointment;
	}
    
    

}