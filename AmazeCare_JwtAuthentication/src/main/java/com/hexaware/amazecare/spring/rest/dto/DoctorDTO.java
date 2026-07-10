package com.hexaware.amazecare.spring.rest.dto;

import java.time.LocalDateTime;
import jakarta.validation.constraints.*;

import org.springframework.stereotype.Component;

@Component
public class DoctorDTO {
	
	

	@NotBlank(message = "Full name must not be empty")
    @Pattern(regexp = "^[A-Za-z ]+$")
    private String fullName;

    @NotBlank(message = "Email must not be empty")
    @Email(message = "Must be a valid email address")
    private String email;

    @NotBlank(message = "Specialty must not be empty")
    @Pattern(regexp = "^[A-Za-z ]+$")
    private String specialty;

    @NotBlank(message = "Qualification must not be empty")
    @Pattern(regexp = "^[A-Za-z0-9 ,.-]+$")
    private String qualification;

    @NotBlank(message = "Designation must not be empty")
    @Pattern(regexp = "^[A-Za-z ]+$")
    private String designation;

    @Min(value = 0, message = "Experience years cannot be a negative number")
    private int experienceYears;
    
   
    @PastOrPresent(message = "Created timestamp must be a past or present time")
    private LocalDateTime createdAt;
    

    
    public DoctorDTO() {}



	public DoctorDTO(
			@NotBlank(message = "Full name must not be empty") @Pattern(regexp = "^[A-Za-z ]+$") String fullName,
			@NotBlank(message = "Email must not be empty") @Email(message = "Must be a valid email address") String email,
			@NotBlank(message = "Specialty must not be empty") @Pattern(regexp = "^[A-Za-z ]+$") String specialty,
			@NotBlank(message = "Qualification must not be empty") @Pattern(regexp = "^[A-Za-z0-9 ,.-]+$") String qualification,
			@NotBlank(message = "Designation must not be empty") @Pattern(regexp = "^[A-Za-z ]+$") String designation,
			@Min(value = 0, message = "Experience years cannot be a negative number") int experienceYears,
			@NotNull(message = "Created timestamp must not be null") @PastOrPresent(message = "Created timestamp must be a past or present time") LocalDateTime createdAt) {
		super();
		
		this.fullName = fullName;
		this.email = email;
		this.specialty = specialty;
		this.qualification = qualification;
		this.designation = designation;
		this.experienceYears = experienceYears;
		this.createdAt = createdAt;
	}




	public String getFullName() {
		return fullName;
	}



	public void setFullName(String fullName) {
		this.fullName = fullName;
	}



	public String getEmail() {
		return email;
	}



	public void setEmail(String email) {
		this.email = email;
	}



	public String getSpecialty() {
		return specialty;
	}



	public void setSpecialty(String specialty) {
		this.specialty = specialty;
	}



	public String getQualification() {
		return qualification;
	}



	public void setQualification(String qualification) {
		this.qualification = qualification;
	}



	public String getDesignation() {
		return designation;
	}



	public void setDesignation(String designation) {
		this.designation = designation;
	}



	public int getExperienceYears() {
		return experienceYears;
	}



	public void setExperienceYears(int experienceYears) {
		this.experienceYears = experienceYears;
	}



	public LocalDateTime getCreatedAt() {
		return createdAt;
	}



	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

    


}