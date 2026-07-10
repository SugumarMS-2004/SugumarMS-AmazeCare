package com.hexaware.amazecare.spring.rest.dto;

import org.springframework.stereotype.Component;
import jakarta.validation.constraints.*;

@Component
public class MedicineDTO {

	
    
    @NotBlank(message = "Medicine name must not be empty")
    @Pattern(regexp = "^[A-Za-z0-9 ]+$")
    private String name;
    
    @NotNull
    private boolean isActive;

   
    public MedicineDTO() {}


	public MedicineDTO(
			@NotBlank(message = "Medicine name must not be empty") @Pattern(regexp = "^[A-Za-z0-9 ]+$") String name,
			@NotNull boolean isActive) {
		super();
		
		this.name = name;
		this.isActive = isActive;
	}


	


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public boolean isActive() {
		return isActive;
	}


	public void setActive(boolean isActive) {
		this.isActive = isActive;
	}

    
}