package com.hexaware.amazecare.spring.rest.dto;

import java.time.LocalDate;
import jakarta.validation.constraints.*;
import java.time.LocalDateTime;
import org.springframework.stereotype.Component;

@Component
public class PatientDTO {

	
    
    @NotBlank(message = "Full name must not be empty")
    @Pattern(regexp = "^[A-Za-z ]+$")
    private String fullName;

    @NotBlank(message = "Email must not be empty")
    @Email(message = "Must be a valid email address")
    private String email;

    @NotBlank(message = "Mobile number must not be empty")
    @Pattern(regexp = "^[0-9]{10}$")
    private String mobileNumber;

    @NotNull(message = "Date of birth must not be empty")
    @Past(message = "Date of birth must be a date in the past")
    private LocalDate dateOfBirth;

    @NotBlank(message = "Gender must not be empty")
    @Pattern(regexp = "^[A-Za-z]+$")
    private String gender;
    
    
    @PastOrPresent(message = "Created timestamp must be a past or present time")
    private LocalDateTime createdAt;
    
    public PatientDTO() {}

	public PatientDTO(
			@NotBlank(message = "Full name must not be empty") @Pattern(regexp = "^[A-Za-z ]+$") String fullName,
			@NotBlank(message = "Email must not be empty") @Email(message = "Must be a valid email address") String email,
			@NotBlank(message = "Mobile number must not be empty") @Pattern(regexp = "^[0-9]{10}$") String mobileNumber,
			@NotNull(message = "Date of birth must not be empty") @Past(message = "Date of birth must be a date in the past") LocalDate dateOfBirth,
			@NotBlank(message = "Gender must not be empty") @Pattern(regexp = "^[A-Za-z]+$") String gender,
			@NotNull(message = "Created timestamp must not be null") @PastOrPresent(message = "Created timestamp must be a past or present time") LocalDateTime createdAt) {
		super();
		
		this.fullName = fullName;
		this.email = email;
		this.mobileNumber = mobileNumber;
		this.dateOfBirth = dateOfBirth;
		this.gender = gender;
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

	public String getMobileNumber() {
		return mobileNumber;
	}

	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}

	public LocalDate getDateOfBirth() {
		return dateOfBirth;
	}

	public void setDateOfBirth(LocalDate dateOfBirth) {
		this.dateOfBirth = dateOfBirth;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

    
}