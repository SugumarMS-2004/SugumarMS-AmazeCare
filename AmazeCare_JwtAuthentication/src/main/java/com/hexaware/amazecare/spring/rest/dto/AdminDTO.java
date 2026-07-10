package com.hexaware.amazecare.spring.rest.dto;

import org.springframework.stereotype.Component;
import jakarta.validation.constraints.*;

@Component
public class AdminDTO {

	 
    
    
    @NotBlank(message = "Full name must not be empty")
    @Pattern(regexp = "^[A-Za-z ]+$", message = "Full name can only contain letters and spaces")
    private String fullName;

    @NotBlank(message = "Email must not be empty")
    @Email(message = "Must be a valid email address")
    private String email;

    @NotBlank(message = "Password must not be empty")
    @Pattern(regexp = "^[A-Za-z0-9@#$]{6,20}$", message = "Password must be between 6 and 20 characters (letters, numbers, or @#$ allowed)")
    private String password;

    public AdminDTO() {}

	public AdminDTO(
			@NotBlank(message = "Full name must not be empty") @Pattern(regexp = "^[A-Za-z ]+$", message = "Full name can only contain letters and spaces") String fullName,
			@NotBlank(message = "Email must not be empty") @Email(message = "Must be a valid email address") String email,
			@NotBlank(message = "Password must not be empty") @Pattern(regexp = "^[A-Za-z0-9@#$]{6,20}$", message = "Password must be between 6 and 20 characters (letters, numbers, or @#$ allowed)") String password) {
		super();
		
		this.fullName = fullName;
		this.email = email;
		this.password = password;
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

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

    
    
    
}    